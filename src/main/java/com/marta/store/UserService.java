package com.marta.store;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserExampleRepository userExampleRepository;
    private final NotificationService notificationService;

    public UserService(UserExampleRepository userExampleRepository, NotificationService notificationService) {
        this.userExampleRepository = userExampleRepository;
        this.notificationService = notificationService;
    }
    public void registerUser(UserExample userExample){
        if (userExampleRepository.findByEmail(userExample.getEmail()) != null){
            throw new IllegalArgumentException("User with email" + userExample.getEmail() + "already exists");
        }
        userExampleRepository.save(userExample);
        notificationService.send( "You registered sucessfully", userExample.getEmail());
    }
}
