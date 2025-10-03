package com.fitness.user.serivces;

import com.fitness.user.dto.RegisterRequest;
import com.fitness.user.dto.RegisterRequest;
import com.fitness.user.dto.UserResponse;
import com.fitness.user.model.User;
import com.fitness.user.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Slf4j
public class UserService {

    private final UserRepository userRepository;

    public UserResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            User  exisitingUser = userRepository.findByEmail(request.getEmail());
            UserResponse response = new UserResponse();
            response.setEmail(exisitingUser.getEmail());
            response.setId(exisitingUser.getId());
            response.setKeycloakId(exisitingUser.getKeycloakId());
            response.setPassword(exisitingUser.getPassword());
            response.setFirstName(exisitingUser.getFirstName());
            response.setLastName(exisitingUser.getLastName());
            response.setCreatedAt(exisitingUser.getCreatedAt());
            response.setUpdatedAt(exisitingUser.getUpdatedAt());
            return response;

        }
        log.info("keycloak" +request.getKeycloakId());
        User user = new User();
        user.setEmail(request.getEmail());
        user.setKeycloakId(request.getKeycloakId());
        user.setPassword(request.getPassword());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());


        userRepository.save(user);
        UserResponse response = new UserResponse();
        response.setEmail(user.getEmail());
        response.setId(user.getId());
        response.setKeycloakId(user.getKeycloakId());
        response.setPassword(user.getPassword());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setCreatedAt(user.getCreatedAt());
        response.setUpdatedAt(user.getUpdatedAt());

        return response;

    }

    public UserResponse getUserProfile(String userId) {
        User user = userRepository.findById(userId).
                orElseThrow(() -> new RuntimeException("User not found"));

        UserResponse response = new UserResponse();
        response.setEmail(user.getEmail());
        response.setId(user.getId());
        response.setPassword(user.getPassword());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setCreatedAt(user.getCreatedAt());
        response.setUpdatedAt(user.getUpdatedAt());
        return response;
    }

    public Boolean existById(String userId) {
        log.info("calling user service for {}" , userId);

        return userRepository.existsByKeycloakId(userId) ;
    }


}
