package com.example.echoclient;

import java.time.Duration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.springframework.boot.http.client.ClientHttpRequestFactoryBuilder;
import org.springframework.boot.http.client.HttpClientSettings;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.web.client.support.RestClientHttpServiceGroupConfigurer;

/**
 * Configures the underlying client for the "echo" HTTP service group.
 *
 * <p>A {@link RestClientHttpServiceGroupConfigurer} is the "group configurer":
 * Spring Boot calls it while building the {@code RestClient} for each group, so
 * we can swap in a request factory backed by a 100-thread executor and a
 * 30 second connection timeout.
 */
@Configuration(proxyBeanMethods = false)
public class HttpClientGroupConfig {

	/** Fixed pool of 100 threads that the JDK HttpClient dispatches requests on. */
	@Bean(destroyMethod = "shutdown")
	ExecutorService echoClientExecutor() {
		return Executors.newFixedThreadPool(100);
	}

	@Bean
	RestClientHttpServiceGroupConfigurer echoGroupConfigurer(ExecutorService echoClientExecutor) {
		ClientHttpRequestFactory requestFactory = ClientHttpRequestFactoryBuilder.jdk()
				.withExecutor(echoClientExecutor)                 // 100 threads
				.build(HttpClientSettings.defaults()
						.withConnectTimeout(Duration.ofSeconds(30))); // 30s connection timeout

		return groups -> groups.filterByName("echo")
				.forEachClient((group, clientBuilder) -> clientBuilder
						.baseUrl("https://echo.zuplo.io")
						.requestFactory(requestFactory));
	}
}
