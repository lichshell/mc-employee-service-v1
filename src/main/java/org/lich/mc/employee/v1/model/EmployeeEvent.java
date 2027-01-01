package org.lich.mc.employee.v1.model;

import java.time.Instant;

public record EmployeeEvent(
        String empId,
        String empType,
        Instant occurredAt
) {}
