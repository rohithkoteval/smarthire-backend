package com.smarthire.notificationservice.configuration;

import com.smarthire.notificationservice.service.DefaultNotificationService;
import com.smarthire.notificationservice.service.NotificationService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
// Add: annotation that checks app.notifications.enabled=true
// Add: annotation that marks this as an auto-configuration
@ConditionalOnProperty(name="app.notifications.enabled",havingValue = "true")
public class NotificationAutoConfiguration {

    // Add: annotation that says "only create this bean if no other
    //       NotificationService bean already exists"
    @Bean
    @ConditionalOnMissingBean(NotificationService.class)
    public NotificationService notificationService() {
        return new DefaultNotificationService();
    }
}
