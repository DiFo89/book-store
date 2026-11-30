package com.example.bookstore.src.features.user.mapper;

import com.example.bookstore.src.features.user.dto.CreateUserDto;
import com.example.bookstore.src.features.user.dto.RootUpdateUserDto;
import com.example.bookstore.src.features.user.dto.UpdateUserDto;
import com.example.bookstore.src.features.user.dto.UserResponseDto;
import com.example.bookstore.src.features.user.entity.Role;
import com.example.bookstore.src.features.user.entity.User;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toEntityFromUpdate(UpdateUserDto updateUserDto, Role role){
        User user = new User();

        user.setFirstName(updateUserDto.firstName());
        user.setLastName(updateUserDto.lastName());
        user.setSecondName(updateUserDto.secondName());
        user.setEmail(updateUserDto.email());
        user.setRole(role);
        return user;
    }
    public User toEntityFromRootUpdate(RootUpdateUserDto rootUpdateuserDto){
        return getUser(rootUpdateuserDto.firstName(), rootUpdateuserDto.lastName(), rootUpdateuserDto.secondName(), rootUpdateuserDto.email(), rootUpdateuserDto.password(), rootUpdateuserDto.login(), rootUpdateuserDto.role(), rootUpdateuserDto.id() );
    }

    public User toEntityFromCreate(CreateUserDto createUserDto){
        return getUser(createUserDto.firstName(), createUserDto.lastName(), createUserDto.secondName(), createUserDto.email(), createUserDto.password(), createUserDto.login(), createUserDto.role() );
    }
    @NonNull
    public static User getUser(String firstName, String lastName, String secondName, String email, String password, String login, Role role) {
        User user = new User();

        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setSecondName(secondName);
        user.setEmail(email);
        user.setPassword(password);
        user.setLogin(login);
        user.setRole(role);
        return user;
    }
    public static User getUser(String firstName, String lastName, String secondName, String email, String password, String login, Role role, Long id) {
        User user = getUser(firstName, lastName, secondName, email, password, login, role);
        user.setId(id);
        return user;
    }


    public UserResponseDto toResponse(User user){
        return new UserResponseDto(user.getId(), user.getFirstName(), user.getLastName(), user.getSecondName(), user.getEmail(), user.getLogin());
    }
}
