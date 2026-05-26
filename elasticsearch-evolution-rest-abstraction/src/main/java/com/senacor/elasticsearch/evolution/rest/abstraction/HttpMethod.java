package com.senacor.elasticsearch.evolution.rest.abstraction;

import java.util.Arrays;
import java.util.Objects;

public enum HttpMethod {

    GET,
    HEAD,
    POST,
    PUT,
    DELETE,
    OPTIONS,
    PATCH;

    public static HttpMethod create(String method) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
