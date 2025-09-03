package de.predic8.customers.pubsubtracepropagation.pubsubopentelemetry;

import org.apache.camel.Endpoint;
import org.apache.camel.component.google.pubsub.GooglePubsubComponent;
import org.apache.camel.component.google.pubsub.GooglePubsubEndpoint;
import org.springframework.stereotype.Component;

import java.util.Map;

/*
 * This class is a patch to the original GooglePubsubComponent to add the traceparent header to the outgoing message and
 * restore the Opentelemetry Context from an incoming message.
 */
@Component
public class GooglePubsubOpentelemetryComponent extends GooglePubsubComponent {
    public static final String TRACEPARENT = "traceparent";

    public GooglePubsubOpentelemetryComponent() {
        super();
    }

    @Override
    protected Endpoint createEndpoint(String uri, String remaining, Map<String, Object> parameters) throws Exception {

        String[] parts = remaining.split(":");

        if (parts.length < 2) {
            throw new IllegalArgumentException(
                    "Google PubSub Endpoint format \"projectId:destinationName[:subscriptionName]\"");
        }

        GooglePubsubEndpoint pubsubEndpoint = new GooglePubsubOpentelemetryEndpoint(uri, this);  // this is the actual patch
        pubsubEndpoint.setProjectId(parts[0]);
        pubsubEndpoint.setDestinationName(parts[1]);
        pubsubEndpoint.setServiceAccountKey(getServiceAccountKey());
        pubsubEndpoint.setAuthenticate(isAuthenticate());

        setProperties(pubsubEndpoint, parameters);

        return pubsubEndpoint;
    }

}
