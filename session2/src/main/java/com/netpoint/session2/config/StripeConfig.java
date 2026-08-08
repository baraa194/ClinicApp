package com.netpoint.session2.config;

import com.stripe.Stripe;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StripeConfig {

    //@Value("${stripe.api.key}")
    private String stripeApiKey;

    @PostConstruct
    public void init() {

        System.out.println("Initializing Stripe with Key: " + stripeApiKey);
        Stripe.apiKey = stripeApiKey;
    }
}
