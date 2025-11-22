package com.marta.store;

import com.marta.store.repositories.ProductCriteriaRepiositoryImpl;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import com.marta.store.services.UserService;
import com.marta.store.repositories.ProductCriteriaRepiositoryImpl;

import static com.fasterxml.jackson.databind.util.ClassUtil.name;

@SpringBootApplication
public class StoreApplication {

	public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(StoreApplication.class, args);
        var service = context.getBean(UserService.class);

        service.fetchProductsBySpecification("prod", null, null);



}}
