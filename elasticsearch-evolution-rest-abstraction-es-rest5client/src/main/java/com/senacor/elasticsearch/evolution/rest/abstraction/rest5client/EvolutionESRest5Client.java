package com.senacor.elasticsearch.evolution.rest.abstraction.rest5client;

import co.elastic.clients.transport.rest5_client.low_level.Request;
import co.elastic.clients.transport.rest5_client.low_level.RequestOptions;
import co.elastic.clients.transport.rest5_client.low_level.Response;
import co.elastic.clients.transport.rest5_client.low_level.Rest5Client;
import com.senacor.elasticsearch.evolution.rest.abstraction.EvolutionRestClient;
import com.senacor.elasticsearch.evolution.rest.abstraction.EvolutionRestResponse;
import com.senacor.elasticsearch.evolution.rest.abstraction.EvolutionRestResponseImpl;
import com.senacor.elasticsearch.evolution.rest.abstraction.HttpMethod;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.ParseException;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.io.entity.StringEntity;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
public class EvolutionESRest5Client implements EvolutionRestClient<Rest5Client> {

    @NonNull
    private final Rest5Client restClient;

    @Override
    public String info() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EvolutionRestResponse execute(@NonNull HttpMethod method, @NonNull String endpoint, Map<String, String> headers, Map<String, String> urlParams, String body) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Rest5Client getUnderlyingClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
