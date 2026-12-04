package org.example.springeducationproj.controller;

import jakarta.validation.Valid;
import org.example.springeducationproj.dto.CreateUserRequest;
import org.example.springeducationproj.dto.UserResponse;
import org.example.springeducationproj.model.User;
import org.example.springeducationproj.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(
            @RequestBody @Valid CreateUserRequest createUserRequest
    ){
        return userService.createUser(createUserRequest);
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable Long id){
        return userService.getUserById(id);
    }
    @GetMapping
    public Page<UserResponse> getAllUsers(
            @PageableDefault(size = 10, page = 0)
            Pageable pageable,
            Sort sort){
        return userService.getAllUsers(pageable);
    }

}
