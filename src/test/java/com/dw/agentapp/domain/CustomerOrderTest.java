package com.dw.agentapp.domain;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CustomerOrderTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(CustomerOrder.class);
        CustomerOrder customerOrder1 = new CustomerOrder();
        customerOrder1.setOrderId(1L);
        CustomerOrder customerOrder2 = new CustomerOrder();
        customerOrder2.setOrderId(customerOrder1.getOrderId());
        assertThat(customerOrder1).isEqualTo(customerOrder2);
        customerOrder2.setOrderId(2L);
        assertThat(customerOrder1).isNotEqualTo(customerOrder2);
        customerOrder1.setOrderId(null);
        assertThat(customerOrder1).isNotEqualTo(customerOrder2);
    }
}
