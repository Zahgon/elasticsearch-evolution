package com.senacor.elasticsearch.evolution.core.internal.migration.execution;

import com.senacor.elasticsearch.evolution.core.internal.model.dbhistory.MigrationScriptProtocol;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * @author Andreas Keefer
 */
public class MigrationScriptProtocolMapper {

    public static final String LOCKED_FIELD_NAME = "locked";

    public static final String CHECKSUM_FIELD_NAME = "checksum";

    public static final String DESCRIPTION_FIELD_NAME = "description";

    public static final String EXECUTION_RUNTIME_IN_MILLIS_FIELD_NAME = "executionRuntimeInMillis";

    public static final String EXECUTION_TIMESTAMP_FIELD_NAME = "executionTimestamp";

    public static final String SUCCESS_FIELD_NAME = "success";

    public static final String VERSION_FIELD_NAME = "version";

    public static final String INDEX_NAME_FIELD_NAME = "indexName";

    public static final String SCRIPT_NAME_FIELD_NAME = "scriptName";

    public Map<String, Object> mapToMap(MigrationScriptProtocol migrationScriptProtocol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrationScriptProtocol mapFromMap(Map<String, Object> mapData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
