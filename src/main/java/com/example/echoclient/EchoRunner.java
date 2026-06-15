package com.example.echoclient;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Calls the declarative {@link EchoService} once at startup to prove the
 * group-configured client works end to end.
 */
@Component
class EchoRunner implements CommandLineRunner {

	private static final Logger log = LoggerFactory.getLogger(EchoRunner.class);

	private final EchoService echoService;

	EchoRunner(EchoService echoService) {
		this.echoService = echoService;
	}

	@Override
	public void run(String... args) {
		Map<?, ?> response = echoService.echo(Map.of("hello", "spring-boot-4.1"));
		log.info("Echo response: {}", response);
	}
}
