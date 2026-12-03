package com.example.bookstore.src.features.user.controller;

import com.example.bookstore.src.features.authorization.entity.UserPrincipal;
import com.example.bookstore.src.features.user.dto.CreateUserDto;
import com.example.bookstore.src.features.user.dto.RootUpdateUserDto;
import com.example.bookstore.src.features.user.dto.UpdateUserDto;
import com.example.bookstore.src.features.user.dto.UserResponseDto;
import com.example.bookstore.src.features.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PatchMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public UserResponseDto updateCurrentUser(@Valid @RequestBody UpdateUserDto updateUserDto, @AuthenticationPrincipal UserPrincipal principal){
        return userService.updateUser(updateUserDto, principal.getUsername());
    }
    @GetMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public UserResponseDto getCurrentUserData(@AuthenticationPrincipal UserPrincipal principal){
        return userService.getUserByLogin(principal.getUsername());
    }

}
