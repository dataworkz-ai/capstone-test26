package com.dw.agentapp.service.mapper;

import com.dw.agentapp.domain.*;
import com.dw.agentapp.service.dto.CustomerOrderDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link CustomerOrder} and its DTO {@link CustomerOrderDTO}.
 */
@Mapper(componentModel = "spring", uses = { CustomerMapper.class })
public interface CustomerOrderMapper extends EntityMapper<CustomerOrderDTO, CustomerOrder> {
    @Mapping(target = "customer", source = "customer", qualifiedByName = "depth5")
    CustomerOrderDTO toDto(CustomerOrder customerOrder);

    @Named("depth1")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "orderId", source = "orderId")
    @Mapping(target = "orderDate", source = "orderDate")
    @Mapping(target = "status", source = "status")
    CustomerOrderDTO toDtoDepth1(CustomerOrder customerOrder);

    @Named("depth2")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "orderId", source = "orderId")
    @Mapping(target = "orderDate", source = "orderDate")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "customer", source = "customer", qualifiedByName = "depth1")
    CustomerOrderDTO toDtoDepth2(CustomerOrder customerOrder);

    @Named("depth3")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "orderId", source = "orderId")
    @Mapping(target = "orderDate", source = "orderDate")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "customer", source = "customer", qualifiedByName = "depth2")
    CustomerOrderDTO toDtoDepth3(CustomerOrder customerOrder);

    @Named("depth4")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "orderId", source = "orderId")
    @Mapping(target = "orderDate", source = "orderDate")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "customer", source = "customer", qualifiedByName = "depth3")
    CustomerOrderDTO toDtoDepth4(CustomerOrder customerOrder);

    @Named("depth5")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "orderId", source = "orderId")
    @Mapping(target = "orderDate", source = "orderDate")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "customer", source = "customer", qualifiedByName = "depth4")
    CustomerOrderDTO toDtoDepth5(CustomerOrder customerOrder);
}
