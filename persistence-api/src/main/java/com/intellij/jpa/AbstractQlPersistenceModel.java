package com.intellij.jpa;

import com.intellij.persistence.facet.PersistenceFacetBase;
import com.intellij.persistence.model.PersistenceMappings;
import com.intellij.persistence.util.PersistenceModelBrowser;
import jakarta.annotation.Nonnull;

import java.util.List;
import java.util.function.BiPredicate;

/**
 * Stub for AbstractQlPersistenceModel - base class for QL persistence models.
 */
public abstract class AbstractQlPersistenceModel {
    protected abstract void processPersistenceMappings(BiPredicate<PersistenceMappings, PersistenceModelBrowser> processor);

    protected abstract boolean isHibernate();

    @Nonnull
    protected abstract List<? extends PersistenceFacetBase> getPersistenceFacets();
}
