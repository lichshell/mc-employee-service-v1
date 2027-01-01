package org.lich.mc.employee.v1.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.lich.mc.employee.v1.model.EmployeeEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.concurrent.CompletableFuture;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class EmployeeEventProducerV1Test {


    private KafkaTemplate<String, EmployeeEvent> kafkaTemplate;
    private EmployeeEventProducerV1 producer;

    @BeforeEach
    void setUp() {
        kafkaTemplate = mock(KafkaTemplate.class);

        producer = new EmployeeEventProducerV1(kafkaTemplate);

        ReflectionTestUtils.setField(
                producer, "topic", "employee-analytics");
    }

    @Test
    void shouldPublishEmployeeEvent() {

        EmployeeEvent event = new EmployeeEvent(
                "EMP1001",
                "PERMANENT",
                java.time.Instant.now()
        );

        when(kafkaTemplate.send(
                "employee-analytics", "EMP1001", event))
                .thenReturn(CompletableFuture.completedFuture(null));

        producer.publish(event);

        verify(kafkaTemplate, times(1))
                .send("employee-analytics", "EMP1001", event);
    }
}