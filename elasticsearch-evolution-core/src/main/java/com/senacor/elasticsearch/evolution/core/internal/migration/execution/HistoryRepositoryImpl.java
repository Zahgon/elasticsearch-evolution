package com.senacor.elasticsearch.evolution.core.internal.migration.execution;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.senacor.elasticsearch.evolution.core.api.MigrationException;
import com.senacor.elasticsearch.evolution.core.api.migration.HistoryRepository;
import com.senacor.elasticsearch.evolution.core.api.migration.MigrationVersion;
import com.senacor.elasticsearch.evolution.core.internal.model.dbhistory.MigrationScriptProtocol;
import com.senacor.elasticsearch.evolution.rest.abstraction.EvolutionRestClient;
import com.senacor.elasticsearch.evolution.rest.abstraction.EvolutionRestResponse;
import lombok.Value;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.*;
import java.util.stream.Collectors;
import static com.senacor.elasticsearch.evolution.core.internal.utils.AssertionUtils.requireNotBlank;
import static com.senacor.elasticsearch.evolution.rest.abstraction.EvolutionRestClient.APPLICATION_JSON_UTF8;
import static com.senacor.elasticsearch.evolution.rest.abstraction.EvolutionRestClient.HEADER_NAME_CONTENT_TYPE;
import static com.senacor.elasticsearch.evolution.rest.abstraction.HttpMethod.*;
import static java.util.Objects.requireNonNull;

/**
 * @author Andreas Keefer
 */
public class HistoryRepositoryImpl implements HistoryRepository {

    private static final Logger logger = LoggerFactory.getLogger(HistoryRepositoryImpl.class);

    private static final String INTERNAL_LOCK_VERSION = "0.1";

    private static final MigrationVersion INTERNAL_VERSIONS = MigrationVersion.fromVersion("0");

    static final String INDEX_TYPE_DOC = "_doc";

    private final EvolutionRestClient<?> restClient;

    private final String historyIndex;

    private final MigrationScriptProtocolMapper migrationScriptProtocolMapper;

    private final int querySize;

    private final ObjectMapper objectMapper;

    public HistoryRepositoryImpl(EvolutionRestClient<?> restClient, String historyIndex, MigrationScriptProtocolMapper migrationScriptProtocolMapper, int querySize, ObjectMapper objectMapper) {
        this.restClient = requireNonNull(restClient, "restClient must not be null");
        this.historyIndex = requireNotBlank(historyIndex, "historyIndex must not be blank: %s", historyIndex);
        this.migrationScriptProtocolMapper = requireNonNull(migrationScriptProtocolMapper, "migrationScriptProtocolMapper must not be null");
        this.querySize = querySize;
        this.objectMapper = objectMapper;
    }

    @Override
    public NavigableSet<MigrationScriptProtocol> findAll() throws MigrationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void saveOrUpdate(MigrationScriptProtocol migrationScriptProtocol) throws MigrationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isLocked() throws MigrationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long executeCountRequest(Optional<String> countQuery) throws IOException {
        final EvolutionRestResponse countResponse = restClient.execute(POST, "/" + historyIndex + "/_count", countQuery.isPresent() ? Map.of(HEADER_NAME_CONTENT_TYPE, APPLICATION_JSON_UTF8) : null, indicesOptions(IndexOptions.lenientExpandOpen()), countQuery.orElse(null));
        validateHttpStatusIs2xx(countResponse, "isLocked");
        final JsonNode countResBody = objectMapper.readTree(countResponse.body().orElseThrow(() -> new IllegalStateException("count response body must be present")));
        return countResBody.get("count").asLong();
    }

    @Override
    public boolean lock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean unlock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void executeLockRequest(boolean lock, String debugContext) throws IOException {
        final Map<String, String> urlParams = new HashMap<>(indicesOptions(IndexOptions.lenientExpandOpen()));
        urlParams.put("requests_per_second", "-1");
        urlParams.put("refresh", "true");
        String body = "{\"script\":" + "{\"source\":\"ctx._source." + MigrationScriptProtocolMapper.LOCKED_FIELD_NAME + " = params.lock\"," + "\"lang\":\"painless\"," + "\"params\":{\"lock\":" + lock + "}" + "}," + "\"size\":1000," + "\"query\":{\"term\":{\"" + MigrationScriptProtocolMapper.LOCKED_FIELD_NAME + "\":{\"value\":" + !lock + "}}}}";
        final EvolutionRestResponse updateByQueryResponse = restClient.execute(POST, "/" + historyIndex + "/_update_by_query", Map.of(HEADER_NAME_CONTENT_TYPE, APPLICATION_JSON_UTF8), urlParams, body);
        if (logger.isDebugEnabled()) {
            logger.debug("{} res: {} (body={})", debugContext, updateByQueryResponse.asString(), updateByQueryResponse.body());
        }
    }

    @Override
    public boolean createIndexIfAbsent() throws MigrationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean hasNotStatusCode2xx(EvolutionRestResponse response) {
        return isNotStatusCode2xx(response.statusCode());
    }

    private boolean isNotStatusCode2xx(int statusCode) {
        return statusCode < 200 || statusCode > 299;
    }

    private void validateHttpStatusIs2xx(EvolutionRestResponse response, String description) throws MigrationException {
        validateHttpStatusIs2xx(response.statusCode(), description + " (" + response.statusReasonPhrase() + ")");
    }

    void validateHttpStatusIs2xx(int statusCode, String description) throws MigrationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * refresh the index to get all pending documents in the index which are currently in the indexing process.
     * This is a bit like a flush in JPA.
     */
    void refresh(String... indices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String expandIndicesForUrl(String... indices) {
        return String.join(",", indices);
    }

    private Map<String, String> indicesOptions(IndexOptions indicesOptions) {
        Map<String, String> nameValuePairs = new HashMap<>();
        nameValuePairs.put("ignore_unavailable", Boolean.toString(indicesOptions.ignoreUnavailable()));
        nameValuePairs.put("allow_no_indices", Boolean.toString(indicesOptions.allowNoIndices()));
        String expandWildcards;
        if (!indicesOptions.expandWildcardsOpen() && !indicesOptions.expandWildcardsClosed()) {
            expandWildcards = "none";
        } else {
            StringJoiner joiner = new StringJoiner(",");
            if (indicesOptions.expandWildcardsOpen()) {
                joiner.add("open");
            }
            if (indicesOptions.expandWildcardsClosed()) {
                joiner.add("closed");
            }
            expandWildcards = joiner.toString();
        }
        nameValuePairs.put("expand_wildcards", expandWildcards);
        return nameValuePairs;
    }

    /**
     * simple replacement for {@link org.elasticsearch.action.support.IndicesOptions}
     */
    private static final class IndexOptions {

        private static final IndexOptions LENIENT_EXPAND_OPEN = new IndexOptions(true, true, true, false);

        private final boolean ignoreUnavailable;

        private final boolean allowNoIndices;

        private final boolean expandWildcardsOpen;

        private final boolean expandWildcardsClosed;

        public IndexOptions(boolean ignoreUnavailable, boolean allowNoIndices, boolean expandWildcardsOpen, boolean expandWildcardsClosed) {
            this.ignoreUnavailable = ignoreUnavailable;
            this.allowNoIndices = allowNoIndices;
            this.expandWildcardsOpen = expandWildcardsOpen;
            this.expandWildcardsClosed = expandWildcardsClosed;
        }

        public static IndexOptions lenientExpandOpen() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean ignoreUnavailable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean allowNoIndices() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean expandWildcardsOpen() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean expandWildcardsClosed() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Value
    static class SearchResponse {

        long took;

        @JsonProperty("timed_out")
        boolean timedOut;

        Hits hits;
    }

    @Value
    static class Hits {

        TotalHits total;

        @JsonProperty("max_score")
        BigDecimal maxScore;

        @JsonProperty("hits")
        List<Hit> hitList;
    }

    @Value
    static class TotalHits {

        long value;

        /**
         * Values of relation:
         * - "eq" = Accurate
         * - "gte" = "Lower bound, including returned documents"
         */
        String relation;
    }

    @Value
    static class Hit {

        @JsonProperty("_id")
        String id;

        @JsonProperty("_source")
        Map<String, Object> source;
    }
}
