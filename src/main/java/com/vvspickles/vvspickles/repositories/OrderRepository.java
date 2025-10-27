package com.vvspickles.vvspickles.repositories;

import com.vvspickles.vvspickles.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

}
