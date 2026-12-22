package org.example.courtcircuit.dataAccess.dao;

import org.example.courtcircuit.dataAccess.entity.OrderEntity;
import org.example.courtcircuit.dataAccess.entity.OrderLineEntity;
import org.example.courtcircuit.dataAccess.entity.OrderLineId;
import org.example.courtcircuit.dataAccess.repository.OrderLineRepository;
import org.example.courtcircuit.dataAccess.repository.OrderRepository;
import org.example.courtcircuit.dataAccess.util.OrderMapper;
import org.example.courtcircuit.model.Order;
import org.example.courtcircuit.model.OrderLine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class OrderDAO implements OrderDataAccess {
    private final OrderRepository orderRepository;
    private final OrderLineRepository orderLineRepository;
    private final OrderMapper orderMapper;

    @Autowired
    public OrderDAO(OrderRepository orderRepository, OrderLineRepository orderLineRepository,
                    OrderMapper orderMapper) {
        this.orderRepository = orderRepository;
        this.orderLineRepository = orderLineRepository;
        this.orderMapper = orderMapper;
    }

    @Override
    public Order save(Order order) {
        // The database gives its number to the order
        OrderEntity savedOrder = orderRepository.save(orderMapper.orderModelToOrderEntity(order));

        // If one line fails, the transaction also cancels the order
        for (OrderLine line : order.getLines()) {
            OrderLineEntity lineEntity = orderMapper.orderLineModelToOrderLineEntity(line);

            lineEntity.setId(new OrderLineId(savedOrder.getId(), line.getProductId()));
            orderLineRepository.save(lineEntity);
        }

        order.setId(savedOrder.getId());

        return order;
    }

    @Override
    public Order findById(Integer id) {
        OrderEntity orderEntity = orderRepository.findById(id).orElse(null);

        if (orderEntity == null) {
            return null;
        }

        List<OrderLine> lines = orderLineRepository.findByIdOrderId(id)
                .stream()
                .map(orderMapper::orderLineEntityToOrderLineModel)
                .toList();
        Order order = orderMapper.orderEntityToOrderModel(orderEntity);

        order.setLines(lines);

        return order;
    }

    @Override
    public void updatePayment(Order order) {
        OrderEntity orderEntity = orderRepository.findById(order.getId()).orElseThrow();

        orderEntity.setPaymentStatus(order.getPaymentStatus());
        orderEntity.setPaymentReference(order.getPaymentReference());
        orderEntity.setPaymentDate(order.getPaymentDate());
        orderRepository.save(orderEntity);
    }
}
