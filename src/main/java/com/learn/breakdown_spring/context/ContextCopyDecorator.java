package com.learn.breakdown_spring.context;

import java.util.Map;

import org.slf4j.MDC;
import org.springframework.core.task.TaskDecorator;

public class ContextCopyDecorator implements TaskDecorator{

	@Override
	public Runnable decorate(Runnable runnable) {
		String tenantid = TenantContext.getTenantId();
		Map<String, String> contextMap = MDC.getCopyOfContextMap();	// Loggin purpose
		
		return () -> {
			try {
				TenantContext.setTenantId(tenantid);
				if(contextMap != null) MDC.setContextMap(contextMap);
				
				runnable.run();
			} finally {
				// Bersihkan thread setelah selesai (Reuse safety)
				TenantContext.clear();
				MDC.clear();
			}
		};
	}

}
