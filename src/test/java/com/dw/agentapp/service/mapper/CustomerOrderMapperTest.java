package com.dw.agentapp.service.mapper;

import org.junit.jupiter.api.BeforeEach;

class CustomerOrderMapperTest {

    private CustomerOrderMapper customerOrderMapper;

    @BeforeEach
    public void setUp() {
        customerOrderMapper = new CustomerOrderMapperImpl();
    }
}
