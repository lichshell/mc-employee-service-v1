package org.lich.mc.employee.v1.service;

import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.Test;
import org.lich.mc.employee.v1.model.EmployeeEvent;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class EventProcessorTest {
    @Test
    void shouldProcessEmployeeEvent() {
        SimpleMeterRegistry registry = new SimpleMeterRegistry();
        EventProcessor processor =
                new EventProcessor(registry);
        EmployeeEvent event = new EmployeeEvent(
                "EMP1001",
                "PERMANENT",
                Instant.now()
        );
        processor.process(event);
        double count = registry
                .get("employee_analytics_processed_total")
                .counter()
                .count();
        assertEquals(1.0, count);
    }
}