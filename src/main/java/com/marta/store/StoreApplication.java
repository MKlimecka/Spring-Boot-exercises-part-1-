package com.marta.store;

import entities.Profile;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import entities.User;
import entities.Address;
import entities.Tag;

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

//		ApplicationContext context = SpringApplication.run(StoreApplication.class, args);
//		var userService = context.getBean(UserService.class);
//		userService.registerUser(new User(1L, "miki@wp.pl", "12345", "miki"));

        var user = User.builder()
                .name("Margo")
                .email("margo@wp.pl")
                .password("haslo")
                .build();

        var address = Address.builder()
                .street("street")
                .city("city")
                .zip("zip")
                .build();

        user.addAddress(address);

        user.addTag("tag1");

        var profile = Profile.builder()
                        .bio("bio")
                                .build();

        user.addProfile(profile);
        profile.setUser(user);
        System.out.println(user);




}}
