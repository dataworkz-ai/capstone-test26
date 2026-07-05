package com.dw.agentapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class CustomerOrderTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static CustomerOrder getCustomerOrderSample1() {
        return new CustomerOrder().orderId(1L).status("status1");
    }

    public static CustomerOrder getCustomerOrderSample2() {
        return new CustomerOrder().orderId(2L).status("status2");
    }

    public static CustomerOrder getCustomerOrderRandomSampleGenerator() {
        return new CustomerOrder().orderId(longCount.incrementAndGet()).status(UUID.randomUUID().toString());
    }
}
