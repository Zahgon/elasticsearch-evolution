package com.senacor.elasticsearch.evolution.core.internal.model.dbhistory;

import com.senacor.elasticsearch.evolution.core.api.migration.MigrationVersion;
import com.senacor.elasticsearch.evolution.core.internal.model.FileNameInfo;
import lombok.Getter;
import lombok.NonNull;
import java.time.OffsetDateTime;
import java.util.Objects;

/**
 * Represents a Script execution in the database.
 *
 * @author Andreas Keefer
 */
public class MigrationScriptProtocol implements FileNameInfo, Comparable<MigrationScriptProtocol> {

    /**
     * not-null
     */
    @Getter
    private MigrationVersion version;

    /**
     * The index this scrip was applied to
     * nullable: in case this migration was not applied for an index pattern lookup
     */
    @Getter
    private String indexName;

    /**
     * migration description
     * not-null
     */
    @Getter
    private String description;

    /**
     * The name of the script to execute for this migration, relative to the configured location.
     * not-null
     */
    @Getter
    private String scriptName;

    /**
     * The checksum of the raw migration script.
     * not-null
     */
    @Getter
    private int checksum;

    /**
     * The timestamp when this migration was applied/executed.
     * not-null
     */
    @Getter
    private OffsetDateTime executionTimestamp;

    /**
     * The runtime in millis of this migration.
     * not-null
     */
    @Getter
    private int executionRuntimeInMillis;

    /**
     * Flag indicating whether the migration was successful or not.
     * not-null
     */
    @Getter
    private boolean success;

    /**
     * a flag to implement a "index lock". If a document in the index is locked, the application will not continue.
     * not-null
     */
    @Getter
    private boolean locked = true;

    public MigrationScriptProtocol setVersion(String version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrationScriptProtocol setVersion(@NonNull MigrationVersion version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrationScriptProtocol setIndexName(String indexName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrationScriptProtocol setDescription(@NonNull String description) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrationScriptProtocol setScriptName(@NonNull String scriptName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrationScriptProtocol setChecksum(int checksum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrationScriptProtocol setExecutionTimestamp(@NonNull OffsetDateTime executionTimestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrationScriptProtocol setExecutionRuntimeInMillis(int executionRuntimeInMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrationScriptProtocol setSuccess(boolean success) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrationScriptProtocol setLocked(boolean locked) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(MigrationScriptProtocol o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
