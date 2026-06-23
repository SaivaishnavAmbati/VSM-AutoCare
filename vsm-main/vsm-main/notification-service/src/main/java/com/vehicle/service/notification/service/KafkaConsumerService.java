package com.vehicle.service.notification.service;

import com.vehicle.service.notification.entity.Notification;
import com.vehicle.service.notification.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class KafkaConsumerService {

    private final NotificationRepository notificationRepository;

    @Autowired
    public KafkaConsumerService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @KafkaListener(topics = "notification-topic", groupId = "notification-group")
    public void consume(String message) {
        // Simple extraction for demonstration. In a real app, message should be JSON.
        // Assuming the target user ID might be part of the message or using a generic one if we can't parse it easily.
        // Or if using keys, the key could be the user ID, but we only have string message here.
        
        Long targetUserId = extractUserIdFromMessage(message);
        
        Notification notification = new Notification();
        notification.setMessage(message);
        notification.setTargetUserId(targetUserId);
        notification.setTimestamp(LocalDateTime.now());
        
        notificationRepository.save(notification);
    }
    
    private Long extractUserIdFromMessage(String message) {
        // Simple mock extraction logic to avoid complexity for this sample
        try {
            if (message.contains("customer ")) {
                String idStr = message.substring(message.lastIndexOf("customer ") + 9).trim();
                return Long.parseLong(idStr);
            }
        } catch (Exception e) {
            // fallback
        }
        return 1L; // default fallback user ID
    }
}
