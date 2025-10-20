package com.marta.store;

public interface NotificationService {
    void send(String message, String recipientEmail);

    void send(String message);
}
