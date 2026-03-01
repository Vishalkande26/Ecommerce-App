package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.demo.entity.Order;
import com.demo.service.OrderService;

import ch.qos.logback.core.model.Model;

@Controller
public class OrderController {

	@Autowired
	private OrderService orderService;
	
	
	
}