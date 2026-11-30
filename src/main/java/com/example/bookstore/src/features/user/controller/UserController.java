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

    //Админские
    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDto createUser(@Valid @RequestBody CreateUserDto createUserDto){
        return userService.createUser(createUserDto);
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable long id){
        userService.deleteUserById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public UserResponseDto rootUpdateUser(@Valid @RequestBody RootUpdateUserDto rootUpdateUserDto){
        return userService.rootUpdateUser(rootUpdateUserDto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public UserResponseDto getUserById(@PathVariable long id){
        return userService.getUserById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping(value = "", consumes = MediaType.APPLICATION_JSON_VALUE)
    public List<UserResponseDto> getUsers(){
        return userService.getUsers();
    }

    //Пользовательские
    @PatchMapping(value = "/current", consumes = MediaType.APPLICATION_JSON_VALUE)
    public UserResponseDto updateCurrentUser(@Valid @RequestBody UpdateUserDto updateUserDto, @AuthenticationPrincipal UserPrincipal principal){
        return userService.updateUser(updateUserDto, principal.getUsername());
    }
    @GetMapping(value = "/current", consumes = MediaType.APPLICATION_JSON_VALUE)
    public UserResponseDto getCurrentUserData(@AuthenticationPrincipal UserPrincipal principal){
        return userService.getUserByLogin(principal.getUsername());
    }

}
