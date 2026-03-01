package com.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.entity.Order;
import com.demo.entity.User;

@Repository
public interface OrderRepo extends JpaRepository<Order, Long> {
	
	public List<Order> findByUser(User user);

}