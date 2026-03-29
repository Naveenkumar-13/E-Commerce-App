package com.gqt.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gqt.model.Order;


public interface OrderRepository extends JpaRepository<Order, Long> {

	List<Order> findByUserName(String name);
	
}