package com.healthcare.appointment.repository;

import com.healthcare.appointment.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
