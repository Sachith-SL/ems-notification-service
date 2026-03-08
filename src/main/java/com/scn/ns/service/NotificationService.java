package com.scn.ns.service;

import com.scn.ns.model.Notification;

import java.util.List;

public interface NotificationService {
    Notification sendNotification(String employeeId, String message);
    List<Notification> getAllNotifications();
}
