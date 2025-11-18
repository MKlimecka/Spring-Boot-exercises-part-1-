package com.marta.store;

import com.marta.store.entities.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import com.marta.store.repositories.UserRepository;

import static com.fasterxml.jackson.databind.util.ClassUtil.name;

@SpringBootApplication
public class StoreApplication {

	public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(StoreApplication.class, args);
        var repository = context.getBean(UserRepository.class);

        repository.deleteById(1L);


}}
