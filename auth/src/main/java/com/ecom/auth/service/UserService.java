package com.ecom.auth.service;

import com.ecom.auth.repository.UserRepository;
import com.ecom.auth.dto.UserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ecom.auth.entity.User;
import java.lang.reflect.Field;


@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User createUser(UserDTO dto) {
        User user = new User();
        
        try {
            // Use reflection to access fields from common-lib UserDTO
            Field nameField = dto.getClass().getDeclaredField("name");
            nameField.setAccessible(true);
            user.setName((String) nameField.get(dto));
            
            Field emailField = dto.getClass().getDeclaredField("email");
            emailField.setAccessible(true);
            user.setEmail((String) emailField.get(dto));
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to access UserDTO fields", e);
        }

        return userRepository.save(user);
    }

    public User getUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
