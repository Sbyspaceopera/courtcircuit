package org.example.courtcircuit.dataAccess.repository;

import org.example.courtcircuit.dataAccess.entity.OrderLineEntity;
import org.example.courtcircuit.dataAccess.entity.OrderLineId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderLineRepository extends JpaRepository<OrderLineEntity, OrderLineId> {
    List<OrderLineEntity> findByIdOrderId(Integer orderId);
}
