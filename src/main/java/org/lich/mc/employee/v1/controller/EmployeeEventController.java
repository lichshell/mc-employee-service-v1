package org.lich.mc.employee.v1.controller;


import org.lich.mc.employee.v1.model.EmployeeEvent;
import org.lich.mc.employee.v1.service.EmployeeEventProducerV1;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/api/employee-event")
public class EmployeeEventController {
    private final EmployeeEventProducerV1 producer;

    public EmployeeEventController(EmployeeEventProducerV1 producer) {
        this.producer = producer;
    }

    @PostMapping("/events")
    public ResponseEntity<String> publishEvent(
            @RequestBody EmployeeEventRequest request) {

        EmployeeEvent event = new EmployeeEvent(
                request.empId(),
                request.empType(),
                Instant.now()
        );

        producer.publish(event);

        return ResponseEntity.accepted()
                .body("Employee analytics event submitted");
    }

    public record EmployeeEventRequest(
            String empId,
            String empType
    ) {}
}
