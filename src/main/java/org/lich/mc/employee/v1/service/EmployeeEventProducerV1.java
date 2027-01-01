package org.lich.mc.employee.v1.service;

import lombok.extern.log4j.Log4j2;
import org.lich.mc.employee.v1.model.EmployeeEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class EmployeeEventProducerV1 {

    private final KafkaTemplate<String, EmployeeEvent> kafkaTemplate;

    @Value("${app.kafka.employee-event-topic}")
    private String topic;

    public EmployeeEventProducerV1(
            KafkaTemplate<String, EmployeeEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(EmployeeEvent event) {
        log.info("Publishing employee analytics event. empId={}, empType={}",
                event.empId(), event.empType());
        kafkaTemplate.send(topic, event.empId(), event)
                .whenComplete((result, exception) -> {
                    if (exception != null) {
                        log.error("Failed to publish employee event. empId={}",
                                event.empId(), exception);
                    } else {
                        log.info("Employee event published successfully. empId={}",
                                event.empId());
                    }
                });
    }
}
