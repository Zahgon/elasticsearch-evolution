package com.senacor.elasticsearch.evolution.rest.abstraction;

import lombok.NonNull;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Abstraction of a REST client for Elasticsearch / OpenSearch.
 *
 * @param <T> The used underlying client type
 */
public interface EvolutionRestClient<T> {

    String HEADER_NAME_CONTENT_TYPE = "Content-Type";

    String APPLICATION_JSON_UTF8 = "application/json; charset=UTF-8";

    /**
     * @return some information about the rest client.
     */
    default String info() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Execute a REST request with the given parameters
     * and returns the response as {@link EvolutionRestResponse}.
     *
     * @throws IOException if the request fails
     */
    EvolutionRestResponse execute(@NonNull HttpMethod method, @NonNull String endpoint, Map<String, String> headers, Map<String, String> urlParams, String body) throws IOException;

    /**
     * @see #execute(HttpMethod, String, Map, Map, String)
     */
    default EvolutionRestResponse execute(@NonNull HttpMethod method, @NonNull String endpoint) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return The Content-Type value if available in the given headers
     */
    default Optional<String> getContentType(Map<String, String> headers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the underlying client used for creating requests
     */
    T getUnderlyingClient();
}
