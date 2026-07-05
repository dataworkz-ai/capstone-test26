package com.dw.agentapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class CustomerTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static Customer getCustomerSample1() {
        return new Customer().customerId(1L).email("email1").firstName("firstName1").lastName("lastName1");
    }

    public static Customer getCustomerSample2() {
        return new Customer().customerId(2L).email("email2").firstName("firstName2").lastName("lastName2");
    }

    public static Customer getCustomerRandomSampleGenerator() {
        return new Customer()
            .customerId(longCount.incrementAndGet())
            .email(UUID.randomUUID().toString())
            .firstName(UUID.randomUUID().toString())
            .lastName(UUID.randomUUID().toString());
    }
}
