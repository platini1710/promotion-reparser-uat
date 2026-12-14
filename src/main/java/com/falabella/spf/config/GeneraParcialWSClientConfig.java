package com.falabella.spf.config;

import com.falabella.spf.soap.client.GeneraParcialWSClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

@Configuration
public class GeneraParcialWSClientConfig {

    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setContextPath("com.falabella.spf.soap.gen");
        return marshaller;
    }

    @Bean
    public GeneraParcialWSClient generaParcialWSClient(Jaxb2Marshaller marshaller) {
        GeneraParcialWSClient client = new GeneraParcialWSClient();
        client.setMarshaller(marshaller);
        client.setUnmarshaller(marshaller);
        return client;
    }
}
