package de.predic8.customers.pubsubtracepropagation;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.component.google.pubsub.GooglePubsubConstants;
import org.apache.camel.telemetry.*;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ReceiveRoute extends RouteBuilder {

  @Override
  public void configure() {

    from("pubsub://local:demo-sub")
//    from("google-pubsub://local:demo-sub")
      .routeId("receive-route")
      .log("Received body: ${body}")
      .process(exchange -> {
        var attrs = exchange.getIn().getHeader(GooglePubsubConstants.ATTRIBUTES, Map.class);
        if (attrs != null && attrs.containsKey("traceparent")) {
          log.info("traceparent received: {}", attrs.get("traceparent"));
        }
      })
    .end();
  }

}
