package com.learn.breakdown_spring.context;

import org.jspecify.annotations.Nullable;
import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

public class CustomRoutingDataSource extends AbstractRoutingDataSource{

	@Override
	protected @Nullable Object determineCurrentLookupKey() {
		return TenantContext.getTenantId();
	}

}
