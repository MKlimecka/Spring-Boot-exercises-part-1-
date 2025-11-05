package com.marta.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class StoreApplication {

	public static void main(String[] args) {

//		ConfigurableApplicationContext context = SpringApplication.run(StoreApplication.class, args);
//		var orderService = context.getBean(OrderService.class);
//		orderService.placeOrder();
//		context.close();

//		ApplicationContext context1 = SpringApplication.run(StoreApplication.class, args);
//		var manager = context1.getBean(NotificationManager.class);
//		manager.sendNotification("This is a test");

		ApplicationContext context = SpringApplication.run(StoreApplication.class, args);
//		var userService = context.getBean(UserService.class);
//		userService.registerUser(new User(1L, "miki@wp.pl", "12345", "miki"));


}}
