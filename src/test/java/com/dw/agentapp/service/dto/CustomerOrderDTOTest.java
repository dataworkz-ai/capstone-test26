package com.dw.agentapp.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import com.dw.agentapp.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CustomerOrderDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(CustomerOrderDTO.class);
        CustomerOrderDTO customerOrderDTO1 = new CustomerOrderDTO();
        customerOrderDTO1.setOrderId(1L);
        CustomerOrderDTO customerOrderDTO2 = new CustomerOrderDTO();
        assertThat(customerOrderDTO1).isNotEqualTo(customerOrderDTO2);
        customerOrderDTO2.setOrderId(customerOrderDTO1.getOrderId());
        assertThat(customerOrderDTO1).isEqualTo(customerOrderDTO2);
        CustomerOrderDTO customerOrderDTO3 = new CustomerOrderDTO();
        customerOrderDTO3.setOrderId(3L);
        assertThat(customerOrderDTO1).isNotEqualTo(customerOrderDTO3);
        CustomerOrderDTO customerOrderDTO4 = new CustomerOrderDTO();
        customerOrderDTO4.setOrderId(null);
        assertThat(customerOrderDTO1).isNotEqualTo(customerOrderDTO4);
    }
}
