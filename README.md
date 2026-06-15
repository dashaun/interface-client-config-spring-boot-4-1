# interface-client-config

A minimal **Spring Boot 4.1** example that configures the *underlying* client of a
declarative HTTP interface using a **group configurer**
(`RestClientHttpServiceGroupConfigurer`).

The `"echo"` group's client uses **100 threads** and a **30s connection timeout**:

```java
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
```

Uses the modular `spring-boot-starter-restclient` — no servlet container (Tomcat).

## Run

```bash
mvn spring-boot:run
```

## Reference documentation

- [Spring Boot — Calling REST Services](https://docs.spring.io/spring-boot/reference/io/rest-client.html)
- [Spring blog — HTTP Service Client Enhancements](https://spring.io/blog/2025/09/23/http-service-client-enhancements/)
- [Spring Framework — REST Clients](https://docs.spring.io/spring-framework/reference/integration/rest-clients.html)
