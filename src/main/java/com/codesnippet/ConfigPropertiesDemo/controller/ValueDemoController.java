package com.codesnippet.ConfigPropertiesDemo.controller;

import com.codesnippet.ConfigPropertiesDemo.service.NotificationServiceWithValue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ValueDemoController {

    private final NotificationServiceWithValue notificationServiceWithValue;

    @Value("${notification.email.from-address}")
    private String emailFromInController;

    public ValueDemoController(NotificationServiceWithValue notificationServiceWithValue) {
        this.notificationServiceWithValue = notificationServiceWithValue;
    }

    @GetMapping("/value-demo/config")
    public Map<String, Object> showRawConfig() {
        return Map.of(
                "emailFromInController", emailFromInController
        );
    }

    @GetMapping("/value-demo/send")
    public String sendNotification() {
        return notificationServiceWithValue.sendTestNotification();
    }
}
