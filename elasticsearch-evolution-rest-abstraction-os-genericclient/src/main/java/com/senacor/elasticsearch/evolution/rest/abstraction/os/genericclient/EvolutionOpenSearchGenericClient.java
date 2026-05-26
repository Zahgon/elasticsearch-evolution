package com.senacor.elasticsearch.evolution.rest.abstraction.os.genericclient;

import com.senacor.elasticsearch.evolution.rest.abstraction.EvolutionRestClient;
import com.senacor.elasticsearch.evolution.rest.abstraction.EvolutionRestResponse;
import com.senacor.elasticsearch.evolution.rest.abstraction.EvolutionRestResponseImpl;
import com.senacor.elasticsearch.evolution.rest.abstraction.HttpMethod;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.opensearch.client.opensearch.OpenSearchClient;
import org.opensearch.client.opensearch.generic.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

@RequiredArgsConstructor
public class EvolutionOpenSearchGenericClient implements EvolutionRestClient<OpenSearchGenericClient> {

    @NonNull
    private final OpenSearchGenericClient openSearchGenericClient;

    public EvolutionOpenSearchGenericClient(@NonNull OpenSearchClient openSearchClient) {
        this(new OpenSearchGenericClient(openSearchClient._transport(), openSearchClient._transportOptions()));
    }

    @Override
    public EvolutionRestResponse execute(@NonNull HttpMethod method, @NonNull String endpoint, Map<String, String> headers, Map<String, String> urlParams, String body) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OpenSearchGenericClient getUnderlyingClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
