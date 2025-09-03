package de.predic8.customers.pubsubtracepropagation;

import de.predic8.customers.pubsubtracepropagation.pubsubopentelemetry.GooglePubsubOpentelemetryComponent;
import org.apache.camel.CamelContext;
import org.apache.camel.opentelemetry2.starter.CamelOpenTelemetry2;
import org.apache.camel.spring.boot.CamelContextConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@CamelOpenTelemetry2
public class PubsubTracePropagationApplication {

    public static void main(String[] args) {
        SpringApplication.run(PubsubTracePropagationApplication.class, args);
    }

    @Bean
    CamelContextConfiguration contextConfiguration(GooglePubsubOpentelemetryComponent googlePubsubOpentelemetry) {
        return new CamelContextConfiguration() {

            @Override
            public void beforeApplicationStart(CamelContext camelContext) {
                camelContext.addComponent("pubsub", googlePubsubOpentelemetry);
            }

            @Override
            public void afterApplicationStart(CamelContext camelContext) {}
        };
    }
}
