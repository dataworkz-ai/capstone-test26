package com.dw.agentapp.service.mapper;

import com.dw.agentapp.domain.*;
import com.dw.agentapp.service.dto.CustomerDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Customer} and its DTO {@link CustomerDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface CustomerMapper extends EntityMapper<CustomerDTO, Customer> {
    @Mapping(target = "customerOrders", ignore = true)
    @Mapping(target = "removeCustomerOrders", ignore = true)
    Customer toEntity(CustomerDTO customerDTO);

    @Named("customerId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "customerId", source = "customerId")
    CustomerDTO toDtoCustomerId(Customer customer);

    @Named("depth1")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "customerId", source = "customerId")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    CustomerDTO toDtoDepth1(Customer customer);

    @Named("depth2")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "customerId", source = "customerId")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    CustomerDTO toDtoDepth2(Customer customer);

    @Named("depth3")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "customerId", source = "customerId")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    CustomerDTO toDtoDepth3(Customer customer);

    @Named("depth4")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "customerId", source = "customerId")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    CustomerDTO toDtoDepth4(Customer customer);

    @Named("depth5")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "customerId", source = "customerId")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    CustomerDTO toDtoDepth5(Customer customer);
}
