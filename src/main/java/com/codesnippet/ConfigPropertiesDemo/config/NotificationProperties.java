package com.codesnippet.ConfigPropertiesDemo.config;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "notification")
@Validated
public class NotificationProperties {
    @Valid
    private Email email;
    private Sms sms;
    private Retry retry;

    @Min(1)
    private int timeoutSeconds;
    @Min(1)
    private int connectionPoolSize;
    private Map<String, String> templates;

    public static class Email {
        private boolean enabled;
        @NotBlank
        private String fromAddress;
        private String supportAddress;
        private int dailyLimit;
        private List<String> defaultRecipients;

        public boolean isEnabled() {
            return enabled;
        }
        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }

        public String getFromAddress() {
            return fromAddress;
        }
        public void setFromAddress(String fromAddress) {
            this.fromAddress = fromAddress;
        }

        public String getSupportAddress() {
            return supportAddress;
        }
        public void setSupportAddress(String supportAddress) {
            this.supportAddress = supportAddress;
        }

        public int getDailyLimit() {
            return dailyLimit;
        }
        public void setDailyLimit(int dailyLimit) {
            this.dailyLimit = dailyLimit;
        }

        public List<String> getDefaultRecipients() {
            return defaultRecipients;
        }
        public void setDefaultRecipients(List<String> defaultRecipients) {
            this.defaultRecipients = defaultRecipients;
        }
    }

    public static class Sms {
        private boolean enabled;
        private String senderId;
        private int dailyLimit;

        public boolean isEnabled() {
            return enabled;
        }
        public void setEnabled(boolean enabled) {
            this.enabled = enabled;
        }

        public String getSenderId() {
            return senderId;
        }
        public void setSenderId(String senderId) {
            this.senderId = senderId;
        }

        public int getDailyLimit() {
            return dailyLimit;
        }
        public void setDailyLimit(int dailyLimit) {
            this.dailyLimit = dailyLimit;
        }
    }

    public static class Retry {
        private int maxAttempts;
        private long backoffMillis;

        public int getMaxAttempts() {
            return maxAttempts;
        }
        public void setMaxAttempts(int maxAttempts) {
            this.maxAttempts = maxAttempts;
        }

        public long getBackoffMillis() {
            return backoffMillis;
        }
        public void setBackoffMillis(long backoffMillis) {
            this.backoffMillis = backoffMillis;
        }
    }

    // getters & setters for outer class

    public Email getEmail() {
        return email;
    }
    public void setEmail(Email email) {
        this.email = email;
    }

    public Sms getSms() {
        return sms;
    }
    public void setSms(Sms sms) {
        this.sms = sms;
    }

    public Retry getRetry() {
        return retry;
    }
    public void setRetry(Retry retry) {
        this.retry = retry;
    }

    public int getTimeoutSeconds() {
        return timeoutSeconds;
    }
    public void setTimeoutSeconds(int timeoutSeconds) {
        this.timeoutSeconds = timeoutSeconds;
    }

    public int getConnectionPoolSize() {
        return connectionPoolSize;
    }
    public void setConnectionPoolSize(int connectionPoolSize) {
        this.connectionPoolSize = connectionPoolSize;
    }

    public Map<String, String> getTemplates() {
        return templates;
    }

    public void setTemplates(Map<String, String> templates) {
        this.templates = templates;
    }
}
