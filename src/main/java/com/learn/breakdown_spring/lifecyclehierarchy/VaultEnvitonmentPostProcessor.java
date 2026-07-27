package com.learn.breakdown_spring.lifecyclehierarchy;

import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

/**
 * Manipulate: application.properties / environment / secrets
 * Example usecase:  Inject secrets from Vault / KMS
 * This happens before ANY bean exists
 * EnvironmentPostProcessor = extension point for external config systems
 * Later in v 4.0.0, use: spring.config.import
 * EnvironmentPostProcessor → legacy approach
 * ApplicationContextInitializer → preferred modern approach
 */
public class VaultEnvitonmentPostProcessor implements EnvironmentPostProcessor{

	@Override
	public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
		Map<String, Object> secrets = fetchFromVault();
		
		environment.getPropertySources().addFirst(
				new MapPropertySource("vault-secrets", secrets)
		);
	}
	
	/**
	 * Example vault response:
	 * {
		  "data": {
		    "data": {
		      "spring.datasource.password": "secret123",
		      "external.cif.api.key": "abc-xyz"
		    }
		  }
		}
	 */
	private Map<String, Object> fetchFromVault() {
		RestTemplate restTemplate = new RestTemplate();
		
		String vaultUrl = "http://localhost:8200/v1/secret/data/bank-app";
		
		HttpHeaders headers = new HttpHeaders();
		headers.set("X-Vault-Token", System.getenv("VAULT_TOKEN"));
		
		HttpEntity<Void> entity = new HttpEntity<>(headers);
		ResponseEntity<Map> response = restTemplate.exchange(
				vaultUrl, HttpMethod.GET, entity, Map.class);
		
		Map<String, Object> body = response.getBody();
		
		// Vault structure: data → data → actual values
	    Map<String, Object> data = (Map<String, Object>) ((Map) body.get("data")).get("data");

	    return data;
	}

}
