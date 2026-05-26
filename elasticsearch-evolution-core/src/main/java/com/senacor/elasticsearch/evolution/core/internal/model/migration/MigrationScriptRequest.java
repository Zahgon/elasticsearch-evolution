package com.senacor.elasticsearch.evolution.core.internal.model.migration;

import com.senacor.elasticsearch.evolution.rest.abstraction.HttpMethod;
import lombok.Getter;
import lombok.ToString;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Represents the HTTP request from the migration script
 *
 * @author Andreas Keefer
 */
@ToString
public final class MigrationScriptRequest implements MigrationRequest {

    /**
     * http method,like POST, PUT or DELETE
     * non-null
     */
    @Getter
    private HttpMethod httpMethod;

    /**
     * relative path to the endpoint without hostname, like /my_index
     * nullable
     */
    @Getter
    private String path;

    /**
     * additional http headers, like Content-Type: application/json
     * May be empty.
     */
    @Getter
    private Map<String, String> httpHeader = new HashMap<>();

    /**
     * HTTP body to send.
     * nullable.
     */
    private StringBuilder body = new StringBuilder();

    public MigrationScriptRequest setHttpMethod(HttpMethod httpMethod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrationScriptRequest setPath(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrationScriptRequest setHttpHeader(Map<String, String> httpHeader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrationScriptRequest addHttpHeader(String header, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrationScriptRequest setBody(String body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrationScriptRequest addToBody(String bodyPart) {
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

    public boolean isBodyEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
