package com.farmatta.payment.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaystackConfig {

    @Value("${paystack.secret.key}")
    private String secretKey;

    @Value("${paystack.webhook.url}")
    private String webhookUrl;

    public String getSecretKey() {
        return secretKey;
    }

    public String getWebhookUrl() {
        return webhookUrl;
    }
}
