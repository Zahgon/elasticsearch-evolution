package com.senacor.elasticsearch.evolution.core.internal.model.migration;

import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * Represents a Migration Script
 *
 * @author Andreas Keefer
 */
@EqualsAndHashCode
public class RawMigrationScript<T extends MigrationContent> {

    /**
     * script file name without any packages/directories
     */
    @Getter
    private String fileName;

    /**
     * raw content of the migration
     */
    @Getter
    private T content;

    public RawMigrationScript<T> setFileName(String fileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RawMigrationScript<T> setContent(T content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
