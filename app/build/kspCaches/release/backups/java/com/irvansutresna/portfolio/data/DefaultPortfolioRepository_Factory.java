package com.irvansutresna.portfolio.data;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class DefaultPortfolioRepository_Factory implements Factory<DefaultPortfolioRepository> {
  @Override
  public DefaultPortfolioRepository get() {
    return newInstance();
  }

  public static DefaultPortfolioRepository_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static DefaultPortfolioRepository newInstance() {
    return new DefaultPortfolioRepository();
  }

  private static final class InstanceHolder {
    static final DefaultPortfolioRepository_Factory INSTANCE = new DefaultPortfolioRepository_Factory();
  }
}
