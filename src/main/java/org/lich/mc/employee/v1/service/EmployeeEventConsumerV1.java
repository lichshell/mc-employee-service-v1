package org.lich.mc.employee.v1.service;

import lombok.extern.log4j.Log4j2;
import org.lich.mc.employee.v1.model.EmployeeEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Log4j2
public class EmployeeEventConsumerV1 {
    private final EventProcessor processor;

    public EmployeeEventConsumerV1(EventProcessor processor) {
        this.processor = processor;
    }

    @KafkaListener(
            topics = "${app.kafka.employee-event-topic}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void consume(EmployeeEvent event) {
        log.info("Received employee analytics event. empId={}, empType={}",
                event.empId(), event.empType());
        processor.process(event);
    }
}
