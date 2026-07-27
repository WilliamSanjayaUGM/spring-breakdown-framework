package com.learn.breakdown_spring.lifecyclehierarchy.exampleclass;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public class CifSoapClient {
	
//	 private final WebServiceTemplate wsTemplate;
//
//	 public CreateCIFResponse createCif(CreateCIFRequest request) {
//	        try {
//	            log.info("Calling CIF SOAP service...");
//
//	            CreateCIFResponse response = (CreateCIFResponse)
//	                    wsTemplate.marshalSendAndReceive(request);
//
//	            log.info("CIF response received: {}", response.getCIFId());
//
//	            return response;
//
//	        } catch (SoapFaultClientException ex) {
//	            log.error("SOAP Fault from CIF", ex);
//	            throw new RuntimeException("CIF SOAP error", ex);
//
//	        } catch (Exception ex) {
//	            log.error("Unexpected error calling CIF", ex);
//	            throw new RuntimeException("CIF unavailable", ex);
//	        }
//	 }
}
