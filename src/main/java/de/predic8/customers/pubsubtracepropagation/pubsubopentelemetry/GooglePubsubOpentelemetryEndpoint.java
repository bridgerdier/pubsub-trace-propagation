package de.predic8.customers.pubsubtracepropagation.pubsubopentelemetry;

import org.apache.camel.*;
import org.apache.camel.component.google.pubsub.GooglePubsubEndpoint;
import org.apache.camel.component.google.pubsub.serializer.DefaultGooglePubsubSerializer;
import org.apache.camel.util.ObjectHelper;

/*
 * This class is a patch to the original GooglePubsubEndpoint to add patched Consumer and Producer classes
 * that implement the OpenTelemetry Context propagation.
 */
public class GooglePubsubOpentelemetryEndpoint extends GooglePubsubEndpoint {
    public GooglePubsubOpentelemetryEndpoint(String uri, Component component) {
        super(uri, component);
    }

    @Override
    public Consumer createConsumer(Processor processor) throws Exception {
        afterPropertiesSet();
        setExchangePattern(ExchangePattern.InOnly);
        GooglePubsubOpentelemetryConsumer consumer = new GooglePubsubOpentelemetryConsumer(this, processor);
        configureConsumer(consumer);
        return consumer;
    }

    @Override
    public Producer createProducer() throws Exception {
        afterPropertiesSet();
        if (ObjectHelper.isEmpty(getSerializer())) {
            setSerializer(new DefaultGooglePubsubSerializer());
        }
        return new GooglePubsubOpentelemetryProducer(this);
    }

}
