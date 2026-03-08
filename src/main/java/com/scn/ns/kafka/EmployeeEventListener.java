package com.scn.ns.kafka;

import com.scn.ns.service.NotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class EmployeeEventListener {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeEventListener.class);

    @Autowired
    private NotificationService notificationService;

    @KafkaListener(topics = "employee-created-topic", groupId = "notification-service")
    public void listenEmployeeCreatedEvent(EmployeeCreatedEvent event) {
        if (event == null || event.getEmployeeId() == null) {
            logger.warn("Skipping employee-created event because employeeId is missing. payload={}", event);
            return;
        }

        String fullName = event.getFullName() != null ? event.getFullName() : "Unknown";
        String department = event.getDepartment() != null
            ? event.getDepartment()
            : (event.getDepartmentId() != null ? event.getDepartmentId() : "Unknown");
        
        String message = String.format("Employee %s created in %s department",
                fullName,
                department);

        notificationService.sendNotification(event.getEmployeeId(), message);
        logger.info("Notification created for employee: {}", event.getEmployeeId());
    }
}