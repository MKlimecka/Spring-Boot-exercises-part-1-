package com.marta.store;

public interface UserExampleRepository {
    void save(UserExample userExample);
    UserExample findByEmail(String email);
}
