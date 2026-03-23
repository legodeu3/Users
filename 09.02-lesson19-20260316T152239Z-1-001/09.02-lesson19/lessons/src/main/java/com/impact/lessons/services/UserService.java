package com.impact.lessons.services;
/*
import com.impact.lessons.database.UserStore;
import com.impact.lessons.models.User;

import java.util.List;

public class UserService {

    private final UserStore store = new UserStore();

    public User createUser(User user) {
        User newUser = new User(
                user.getUsername(),
                user.getEmail(),
                user.getPassword(),
                user.getRole()
        );
        return store.save(newUser);
    }

    public List<User> getAllUsers() {

        return store.findAll();
    }
}
*/

import com.impact.lessons.DTO.CreateUserRequest;
import com.impact.lessons.repository.CredentialsRepository;
import com.impact.lessons.repository.UserPersonalDataRepository;
import com.impact.lessons.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final CredentialsRepository credentialsRepository;
    private final UserPersonalDataRepository personalDataRepository;

    public UserService(
            UserRepository userRepository,
            CredentialsRepository credentialsRepository,
            UserPersonalDataRepository personalDataRepository) {
        this.userRepository = userRepository;
        this.credentialsRepository = credentialsRepository;
        this.personalDataRepository = personalDataRepository;
    }

    public void createUser(CreateUserRequest request) {
    }
}
