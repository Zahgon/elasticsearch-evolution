package com.senacor.elasticsearch.evolution.core.internal.migration.execution;

import com.senacor.elasticsearch.evolution.core.api.MigrationException;
import com.senacor.elasticsearch.evolution.core.api.config.ElasticsearchEvolutionConfig;
import com.senacor.elasticsearch.evolution.core.api.migration.HistoryRepository;
import com.senacor.elasticsearch.evolution.core.api.migration.MigrationService;
import com.senacor.elasticsearch.evolution.core.api.migration.MigrationVersion;
import com.senacor.elasticsearch.evolution.core.api.migration.java.Context;
import com.senacor.elasticsearch.evolution.core.internal.model.dbhistory.MigrationScriptProtocol;
import com.senacor.elasticsearch.evolution.core.internal.model.migration.JavaMigrationRequestContent;
import com.senacor.elasticsearch.evolution.core.internal.model.migration.MigrationScriptRequest;
import com.senacor.elasticsearch.evolution.core.internal.model.migration.ParsedMigration;
import com.senacor.elasticsearch.evolution.core.internal.utils.RandomUtils;
import com.senacor.elasticsearch.evolution.rest.abstraction.EvolutionRestClient;
import com.senacor.elasticsearch.evolution.rest.abstraction.EvolutionRestResponse;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.nio.charset.Charset;
import java.time.OffsetDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import static com.senacor.elasticsearch.evolution.core.internal.utils.AssertionUtils.requireCondition;
import static java.util.Objects.requireNonNull;

/**
 * @author Andreas Keefer
 */
public class MigrationServiceImpl implements MigrationService {

    private static final Logger logger = LoggerFactory.getLogger(MigrationServiceImpl.class);

    private final HistoryRepository historyRepository;

    private final int waitUntilUnlockedMinTimeInMillis;

    private final int waitUntilUnlockedMaxTimeInMillis;

    private final EvolutionRestClient<?> restClient;

    private final String defaultContentType;

    private final Charset encoding;

    private final boolean validateOnMigrate;

    private final ElasticsearchEvolutionConfig config;

    private final boolean outOfOrder;

    private final String baselineVersion;

    public MigrationServiceImpl(HistoryRepository historyRepository, int waitUntilUnlockedMinTimeInMillis, int waitUntilUnlockedMaxTimeInMillis, EvolutionRestClient<?> restClient, @NonNull ElasticsearchEvolutionConfig config) {
        this.historyRepository = requireNonNull(historyRepository, "historyRepository must not be null");
        this.restClient = requireNonNull(restClient, "restClient must not be null");
        this.defaultContentType = requireNonNull(config.getDefaultContentType());
        this.encoding = requireNonNull(config.getEncoding());
        this.validateOnMigrate = config.isValidateOnMigrate();
        this.config = config;
        this.waitUntilUnlockedMinTimeInMillis = requireCondition(waitUntilUnlockedMinTimeInMillis, min -> min >= 0 && min <= waitUntilUnlockedMaxTimeInMillis, "waitUntilUnlockedMinTimeInMillis (%s) must not be negative and must not be greater than waitUntilUnlockedMaxTimeInMillis (%s)", waitUntilUnlockedMinTimeInMillis, waitUntilUnlockedMaxTimeInMillis);
        this.waitUntilUnlockedMaxTimeInMillis = waitUntilUnlockedMaxTimeInMillis;
        this.baselineVersion = config.getBaselineVersion();
        this.outOfOrder = config.isOutOfOrder();
    }

    @Override
    @NonNull
    public List<MigrationScriptProtocol> executePendingScripts(@NonNull Collection<ParsedMigration<?>> migrationScripts) throws MigrationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<MigrationScriptProtocol> executePendingScriptsWithLock(Collection<ParsedMigration<?>> migrationScripts) throws MigrationException {
        final List<MigrationScriptProtocol> executedScripts = new ArrayList<>();
        try {
            historyRepository.createIndexIfAbsent();
            waitUntilUnlocked();
            // set a logical index lock
            if (!historyRepository.lock()) {
                throw new MigrationException("could not lock the elasticsearch-evolution history index");
            }
            // get scripts which needs to be executed
            List<ParsedMigration<?>> scriptsToExecute = getPendingScriptsToBeExecuted(migrationScripts);
            // now execute scripts and write protocols to history index
            for (ParsedMigration<?> script : scriptsToExecute) {
                // execute scripts
                ExecutionResult res = executeMigration(script);
                MigrationScriptProtocol executedScriptProtocol = res.getProtocol();
                logger.info("executed migration {}", executedScriptProtocol);
                executedScripts.add(executedScriptProtocol);
                // write protocols to history index
                historyRepository.saveOrUpdate(executedScriptProtocol);
                if (res.getError().isPresent()) {
                    throw res.getError().get();
                }
            }
        } finally {
            // release logical index lock
            if (!historyRepository.unlock()) {
                throw new MigrationException("could not release the elasticsearch-evolution history index lock! Maybe you have to release it manually.");
            }
        }
        return executedScripts;
    }

    /**
     * executes the given migrations and returns a protocol ready to save in the history index
     *
     * @param migrationToExecute the migrations to execute
     * @return unsaved protocol
     */
    ExecutionResult executeMigration(ParsedMigration<?> migrationToExecute) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public List<ParsedMigration<?>> getPendingScriptsToBeExecuted(@NonNull Collection<ParsedMigration<?>> migrationScripts) throws MigrationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validateOnMigrateIfEnabled(MigrationScriptProtocol protocol, ParsedMigration<?> parsedMigration) {
        // failed scripts can be edited and retried, but successfully executed scripts may not be modified afterward
        if (validateOnMigrate && protocol.isSuccess() && protocol.getChecksum() != parsedMigration.getChecksum()) {
            throw new MigrationException(("""
                The logged execution for the migration version %s (%s) \
                has a different checksum from the given migration! \
                Modifying already-executed migrations is not supported.\
                """).formatted(protocol.getVersion(), protocol.getScriptName()));
        }
    }

    /**
     * wait until the elasticsearch-evolution history index is unlocked
     */
    void waitUntilUnlocked() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequiredArgsConstructor(access = AccessLevel.PRIVATE)
    static class ExecutionResult {

        @Getter
        private final MigrationScriptProtocol protocol;

        @Getter
        private final Optional<RuntimeException> error;
    }
}
