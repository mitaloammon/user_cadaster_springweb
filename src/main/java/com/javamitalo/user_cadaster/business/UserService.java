package com.javamitalo.user_cadaster.business;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.javamitalo.user_cadaster.infrastructure.entity.User;
import com.javamitalo.user_cadaster.infrastructure.repository.UserRepository;

@Service

public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public void saveUser(User user) {
        String hash = passwordEncoder.encode(user.getPassword());
        user.setPassword(hash);
        repository.saveAndFlush(user);
    }

    public User searchUserByEmail(String email) {
        return repository.findByEmail(email).orElseThrow(
            () -> new RuntimeException("Email not found")
        );
    }

    public void deleteUserByEmail(String email) {
        repository.deleteByEmail(email);
    }

    public void updateUserByEmail(Integer id, User user) {
        User userEntity = repository.findById(id).orElseThrow(() -> new RuntimeException("User not found!"));
        User userUpdated = User.builder()
            .email(user.getEmail() != null ? user.getEmail() : userEntity.getEmail())
            .name(user.getName() != null ? user.getName() : userEntity.getName())
            .password(
                        user.getPassword() != null
                        ? passwordEncoder.encode(user.getPassword())
                        : userEntity.getPassword()
                    )
            .number(user.getNumber() != null ? user.getNumber() : userEntity.getNumber())
            .id(userEntity.getId())
            .build();

            repository.saveAndFlush(userUpdated);
    }

}
