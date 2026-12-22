package org.example.courtcircuit.dataAccess.util;

import org.example.courtcircuit.dataAccess.entity.OrderEntity;
import org.example.courtcircuit.dataAccess.entity.OrderLineEntity;
import org.example.courtcircuit.model.Order;
import org.example.courtcircuit.model.OrderLine;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {ClientMapper.class, LocalityMapper.class})
public interface OrderMapper {
    OrderEntity orderModelToOrderEntity(Order order);

    // The lines are read separately by OrderDAO
    @Mapping(target = "lines", ignore = true)
    Order orderEntityToOrderModel(OrderEntity orderEntity);

    // The id is set by OrderDAO, once the order has its number
    @Mapping(target = "id", ignore = true)
    @Mapping(source = "unitPrice", target = "priceAtTheTime")
    @Mapping(source = "name", target = "nameAtTheTime")
    OrderLineEntity orderLineModelToOrderLineEntity(OrderLine orderLine);

    @Mapping(source = "id.productId", target = "productId")
    @Mapping(source = "priceAtTheTime", target = "unitPrice")
    @Mapping(source = "nameAtTheTime", target = "name")
    OrderLine orderLineEntityToOrderLineModel(OrderLineEntity orderLineEntity);
}
