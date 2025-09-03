package de.predic8.customers.pubsubtracepropagation;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class SendRoute extends RouteBuilder {

  @Override
  public void configure() throws Exception {

    log.info("Configuring SendRoute...");
    from("timer://foo?repeatCount=1")
            .routeId("send-route")
            .log("#### 1 Starting send route...")
      .setBody(constant("Hello at " + System.currentTimeMillis()))
      .log("Publishing message")
//      .to("google-pubsub://local:demo-topic")
      .to("pubsub://local:demo-topic")
      .end();
  }

}
