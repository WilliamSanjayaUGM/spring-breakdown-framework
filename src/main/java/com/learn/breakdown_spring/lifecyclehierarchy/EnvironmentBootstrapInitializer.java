package com.learn.breakdown_spring.lifecyclehierarchy;

import java.util.Map;

import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.MapPropertySource;

/**
 * Multi environment bootstrap:
 * You DON'T want this logic inside application.yml because it's dynamic / secured / external
 * But even here, modern Spring prefers:
 * ConfigData API (custom loader) over initializer
 */
public class EnvironmentBootstrapInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext>{

	@Override
	public void initialize(ConfigurableApplicationContext applicationContext) {
		String env = System.getenv("APP_ENV");
		
		String cifUrl = switch (env) {
	        case "DEV" -> "http://mock-cif";
	        case "SIT" -> "http://sit-cif";
	        case "PROD" -> fetchFromSecureConfig();
	        default -> throw new RuntimeException("Unknown env");
	    };
	    applicationContext.getEnvironment().getPropertySources().addFirst(
            new MapPropertySource("dynamic-env",
                Map.of("cif.soap.url", cifUrl))
        );
	}
	
	private String fetchFromSecureConfig() {
        return "https://secure-prod-cif";
    }
}
