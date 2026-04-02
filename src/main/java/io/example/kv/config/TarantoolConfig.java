package io.example.kv.config;

import io.tarantool.client.box.TarantoolBoxClient;
import io.tarantool.client.factory.TarantoolFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TarantoolConfig {

    @Value("${tarantool.host}")
    private String host;

    @Value("${tarantool.port}")
    private int port;

    @Value("${tarantool.username}")
    private String username;

    @Value("${tarantool.password}")
    private String password;

    @Bean
    public TarantoolBoxClient tarantoolClient() throws Exception {
        return TarantoolFactory.box()
                .withHost(host)
                .withPort(port)
                .withUser(username)
                .withPassword(password)
                .build();
    }
}
