package com.marta.store.services;

import com.marta.store.entities.Address;
import com.marta.store.entities.User;
import com.marta.store.repositories.AddressRepository;
import com.marta.store.repositories.ProfileRepository;
import com.marta.store.repositories.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.server.DelegatingServerHttpResponse;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final AddressRepository addressRepository;
    private final EntityManager entityManager;

    @Transactional
    public void showEntityStates(){
        var user = User.builder()
                .name("Margo")
                .password("password")
                .email("email")
                .build();
        if (entityManager.contains(user))
            System.out.println("Persistant");
        else
            System.out.println("Transient/ Detached");

        userRepository.save(user);

        if (entityManager.contains(user))
            System.out.println("Persistant");
        else
            System.out.println("Transient/ Detached");
    }

    @Transactional
    public void showRelatedEntities(){
        var profile = profileRepository.findById(2L).orElseThrow();
        System.out.println(profile.getUser().getName());
    }

    public void fetchAddress(){
        var address = addressRepository.findById(2L).orElseThrow();
    }

    public void persistRelated(){
        var user = User.builder()
                .name("Miki")
                .password("123")
                .email("email")
                .build();
        var address = Address.builder()
                .street("street")
                .city("city")
                .zip("12345")
                .build();

        user.addAddress(address);
        userRepository.save(user);

    }
    public void deleteRelated(){
        userRepository.deleteById(4L);
    }

}
