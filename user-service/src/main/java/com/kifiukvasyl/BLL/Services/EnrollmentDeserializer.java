package com.kifiukvasyl.BLL.Services;

import com.kifiukvasyl.model.EnrollmentEvent;
import io.quarkus.kafka.client.serialization.ObjectMapperDeserializer;

public class EnrollmentDeserializer extends ObjectMapperDeserializer<EnrollmentEvent> {

    public EnrollmentDeserializer() {

        super(EnrollmentEvent.class);
    }
}
