package com.orbitapay.clientes.infrastructure.config;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import com.orbitapay.clientes.infrastructure.security.FiltroDeChamadaInterna;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient authRestClient(@Value("${orbita.servicos.auth}") String urlDoServicoDeAuth,
            @Value("${orbita.segredo-interno:}") String segredoInterno,
            @Value("${orbita.http.timeout-de-leitura:5s}") Duration timeoutDeLeitura) {
        SimpleClientHttpRequestFactory fabrica = new SimpleClientHttpRequestFactory();
        fabrica.setConnectTimeout(Duration.ofSeconds(2));
        fabrica.setReadTimeout(timeoutDeLeitura);
        return RestClient.builder().baseUrl(urlDoServicoDeAuth).requestFactory(fabrica)
                .defaultHeader(FiltroDeChamadaInterna.CABECALHO, segredoInterno)
                .build();
    }
}
