package org.lablink.integration.science.core;

import org.springframework.http.HttpStatusCode;
import org.springframework.web.client.RestClient;

/**
 * Абстрактный класс для получения данных
 * @param <T>
 */
public abstract class AbstractScienceProvider<T> implements ScienceIntegration<T> {
    protected final RestClient restClient;

    protected AbstractScienceProvider(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public T fetchData(String orcidId) {
        return assembleData(orcidId);
    }

    protected abstract T assembleData(String orcidId);

    protected <R> R executeGet(String path, Class<R> responseClass, Object... uriVariables) {
        return restClient.get()
                .uri(path, uriVariables)
                .retrieve()
                .body(responseClass);
    }
}