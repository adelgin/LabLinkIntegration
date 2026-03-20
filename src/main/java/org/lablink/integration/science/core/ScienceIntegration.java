package org.lablink.integration.science.core;

public interface ScienceIntegration<T> {
    T fetchData(String orcidId);
}