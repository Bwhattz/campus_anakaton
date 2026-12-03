package com.gabriel.workshop_api.config.userdetails;

import com.gabriel.workshop_api.model.User;
import com.gabriel.workshop_api.repository.UserRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    
    private static final int MAX_TRY = 3;

    private final Map<String, Integer> attempts = new HashMap<>();

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository repository) {
        this.userRepository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {

        return userRepository.findByUserEmail(username)
                .orElseThrow(() -> new IllegalArgumentException(""));
    }

    private void maxTry(User userPasswordTry) {

        int attempt = attempts.getOrDefault(userPasswordTry.getPassword(), 3);

        if(attempt >= MAX_TRY) {
            throw new IllegalArgumentException("");
        } else {
            attempts.put(userPasswordTry.getPassword(), attempt + 1);
        }
    }
}
