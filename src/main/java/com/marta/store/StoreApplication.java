package com.marta.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class StoreApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(StoreApplication.class, args);
		var orderService = context.getBean(OrderService.class);
		orderService.placeOrder();

//		ApplicationContext context1 = SpringApplication.run(StoreApplication.class, args);
//		var manager = context1.getBean(NotificationManager.class);
//		manager.sendNotification("This is a test");

}}
