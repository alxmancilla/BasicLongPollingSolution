package com.example.notifications.controller;

import com.example.notifications.model.Notification;
import com.example.notifications.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
    @Autowired
    private NotificationService notificationService;

    // Long polling endpoint for unread notification count
    @GetMapping("/count")
    public ResponseEntity<Map<String, Object>> getUnreadCount(@RequestParam String userId) throws InterruptedException {
        int maxWait = 30; // seconds
        int waited = 0;
        int count = notificationService.getUnreadNotifications(userId).size();
        while (count == 0 && waited < maxWait) {
            TimeUnit.SECONDS.sleep(2);
            waited += 2;
            count = notificationService.getUnreadNotifications(userId).size();
        }
        Map<String, Object> response = new HashMap<>();
        response.put("count", count);
        return ResponseEntity.ok(response);
    }

    // Mark all notifications as read for a user
    @PostMapping("/read")
    public ResponseEntity<Void> markAllAsRead(@RequestParam String userId) {
        notificationService.markAllAsRead(userId);
        return ResponseEntity.ok().build();
    }

    // Generate a notification for a user (for testing/demo)
    @PostMapping("/generate")
    public ResponseEntity<Notification> generateNotification(@RequestParam String userId, @RequestParam String message) {
        Notification notification = notificationService.createNotification(userId, message);
        return ResponseEntity.ok(notification);
    }

    // Get all notifications for a user
    @GetMapping
    public ResponseEntity<List<Notification>> getAllNotifications(@RequestParam String userId) {
        return ResponseEntity.ok(notificationService.getAllNotifications(userId));
    }
}
