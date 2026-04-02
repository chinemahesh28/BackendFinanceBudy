package com.example.BackendFinance.service;

import com.example.BackendFinance.entity.User;
import com.example.BackendFinance.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final com.example.BackendFinance.repository.AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, com.example.BackendFinance.repository.AccountRepository accountRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @org.springframework.transaction.annotation.Transactional
    public User createUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepository.save(user);
        
        // Create default account
        com.example.BackendFinance.entity.Account defaultAccount = com.example.BackendFinance.entity.Account.builder()
                .name("Main Wallet")
                .type("CASH")
                .balance(java.math.BigDecimal.ZERO)
                .user(savedUser)
                .build();
        accountRepository.save(defaultAccount);

        return savedUser;
    }

    public Optional<User> findByUsername(String identifier) {
        return userRepository.findByUsername(identifier)
                .or(() -> userRepository.findByEmail(identifier));
    }
}
