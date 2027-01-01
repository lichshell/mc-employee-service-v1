package org.lich.mc.employee.v1.service;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.extern.log4j.Log4j2;
import org.lich.mc.employee.v1.model.EmployeeEvent;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class EventProcessor {
    private final Counter processedCounter;

    public EventProcessor(MeterRegistry meterRegistry) {
        this.processedCounter = Counter.builder(
                        "employee_analytics_processed_total")
                .description("Total employee analytics events processed")
                .register(meterRegistry);
    }

    public void process(EmployeeEvent event) {
        log.info("Processing employee analytics event. empId={}, empType={}",
                event.empId(), event.empType());
        processedCounter.increment();
        log.info("Employee analytics processing completed. empId={}",
                event.empId());
    }
}
