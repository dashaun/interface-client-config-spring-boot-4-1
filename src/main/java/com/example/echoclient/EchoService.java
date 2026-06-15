package com.example.echoclient;

import java.util.Map;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.PostExchange;

/**
 * Declarative HTTP interface. No implementation is written — Spring Boot
 * generates a proxy and binds it to the "echo" client group.
 */
interface EchoService {

	@PostExchange("/")
	Map<?, ?> echo(@RequestBody Map<String, String> message);
}
