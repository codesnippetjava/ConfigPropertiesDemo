package com.codesnippet.ConfigPropertiesDemo.service;

import com.codesnippet.ConfigPropertiesDemo.config.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceWithValue {

    private static final Logger log = LoggerFactory.getLogger(NotificationServiceWithValue.class);
    @Autowired
    NotificationProperties notificationProperties;
    @Autowired
    NotificationGeneralProperties generalProperties;


    public String sendTestNotification() {
        log.info("Templates: {}", notificationProperties.getTemplates());

        NotificationProperties.Email email = notificationProperties.getEmail();
        NotificationProperties.Sms sms = notificationProperties.getSms();
        NotificationProperties.Retry retry = notificationProperties.getRetry();
        log.info("Email enabled: {}", email.isEnabled());
        log.info("Email from: {}", email.getFromAddress());
        log.info("Email support: {}", email.getSupportAddress());
        log.info("Email daily limit: {}", email.getDailyLimit());
        log.info("Default List: {}", email.getDefaultRecipients());

        log.info("SMS enabled: {}", sms.isEnabled());
        log.info("SMS sender ID: {}", sms.getSenderId());
        log.info("SMS daily limit: {}", sms.getDailyLimit());

        log.info("Retry: maxAttempts={}, backoffMillis={}", retry.getMaxAttempts(), retry.getBackoffMillis());
        log.info("Timeout seconds: {}", generalProperties.getTimeoutSeconds());
        log.info("Connection pool size: {}", generalProperties.getConnectionPoolSize());

        // Simulate some logic based on configuration
        if (!email.isEnabled() && !sms.isEnabled()) {
            return "No channels enabled. Cannot send notification.";
        }

        String channel = email.isEnabled() ? "EMAIL" : "SMS";
        return "Notification sent using @ConfigurationProperties!";

    }
}
