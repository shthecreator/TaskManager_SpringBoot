package org.example.springeducationproj.service;

import jakarta.persistence.EntityNotFoundException;
//import jakarta.transaction.Transactional;
import org.example.springeducationproj.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import org.example.springeducationproj.dto.CreateUserRequest;
import org.example.springeducationproj.dto.UserResponse;
import org.example.springeducationproj.exception.UserAlreadyExistsExeption;
import org.example.springeducationproj.model.User;
import org.example.springeducationproj.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Transactional
    public UserResponse createUser(CreateUserRequest userRequest){

        if(userRepository.existsByEmail(userRequest.email()))
            throw new UserAlreadyExistsExeption("Пользователь уже существует");

        User user = new User(userRequest.name(), userRequest.email());

        userRepository.save(user);

        return toResponse(user);
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id){

        User user = userRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Пользователь не найден")
        );

        return toResponse(user);
    }

    @Transactional(readOnly = true)
    public Page<UserResponse> getAllUsers(Pageable pageable){
        Page<User> page =  userRepository.findAll(pageable);
        return page.map(this::toResponse);
    }

    private UserResponse toResponse(User user){
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail());
    }
}
