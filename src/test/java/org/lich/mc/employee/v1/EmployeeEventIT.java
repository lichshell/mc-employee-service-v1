package org.lich.mc.employee.v1;

import org.junit.jupiter.api.Test;
import org.lich.mc.employee.v1.model.EmployeeEvent;
import org.lich.mc.employee.v1.service.EmployeeEventProducerV1;
import org.lich.mc.employee.v1.service.EventProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.Instant;

import static org.mockito.Mockito.timeout;
import static org.mockito.Mockito.verify;

@SpringBootTest(properties = {
        "spring.kafka.bootstrap-servers=${spring.embedded.kafka.brokers}",
        "spring.kafka.consumer.auto-offset-reset=earliest"
})
@EmbeddedKafka(
        partitions = 1,
        topics = "employee-event"
)

public class EmployeeEventIT {


    @Autowired
    private EmployeeEventProducerV1 producer;

    @MockitoBean
    private EventProcessor processor;

    @Test
    void shouldPublishAndConsumeEmployeeEvent() {

        EmployeeEvent event = new EmployeeEvent(
                "EMP1001",
                "PERMANENT",
                Instant.now()
        );

        producer.publish(event);

        // Wait for the asynchronous Kafka listener to process the event.
        verify(processor, timeout(10000)).process(event);
    }
}
