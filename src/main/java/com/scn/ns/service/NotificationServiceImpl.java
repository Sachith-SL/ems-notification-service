package com.scn.ns.service;

import com.scn.ns.model.Notification;
import com.scn.ns.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Override
    public Notification sendNotification(String employeeId, String message) {
        Objects.requireNonNull(employeeId, "employeeId must not be null");
        Notification notification = new Notification(employeeId, message);
        return notificationRepository.save(notification);
    }

    @Override
    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }
}
