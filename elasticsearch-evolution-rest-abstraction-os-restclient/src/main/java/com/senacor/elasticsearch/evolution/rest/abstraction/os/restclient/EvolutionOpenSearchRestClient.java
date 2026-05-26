package com.senacor.elasticsearch.evolution.rest.abstraction.os.restclient;

import com.senacor.elasticsearch.evolution.rest.abstraction.EvolutionRestClient;
import com.senacor.elasticsearch.evolution.rest.abstraction.EvolutionRestResponse;
import com.senacor.elasticsearch.evolution.rest.abstraction.EvolutionRestResponseImpl;
import com.senacor.elasticsearch.evolution.rest.abstraction.HttpMethod;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.apache.http.HttpEntity;
import org.apache.http.entity.ContentType;
import org.apache.http.nio.entity.NStringEntity;
import org.apache.http.util.EntityUtils;
import org.opensearch.client.Request;
import org.opensearch.client.RequestOptions;
import org.opensearch.client.Response;
import org.opensearch.client.RestClient;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
public class EvolutionOpenSearchRestClient implements EvolutionRestClient<RestClient> {

    @NonNull
    private final RestClient restClient;

    @Override
    public String info() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EvolutionRestResponse execute(@NonNull HttpMethod method, @NonNull String endpoint, Map<String, String> headers, Map<String, String> urlParams, String body) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RestClient getUnderlyingClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
