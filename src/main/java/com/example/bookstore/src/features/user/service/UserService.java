package com.example.bookstore.src.features.user.service;

import com.example.bookstore.src.features.user.dto.CreateUserDto;
import com.example.bookstore.src.features.user.dto.RootUpdateUserDto;
import com.example.bookstore.src.features.user.dto.UpdateUserDto;
import com.example.bookstore.src.features.user.dto.UserResponseDto;
import com.example.bookstore.src.features.user.entity.User;
import com.example.bookstore.src.features.user.exceptions.UserLoginIsAlreadyExists;
import com.example.bookstore.src.features.user.exceptions.UserNotFoundException;
import com.example.bookstore.src.features.user.exceptions.UserWithLoginNotFound;
import com.example.bookstore.src.features.user.mapper.UserMapper;
import com.example.bookstore.src.features.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    UserService(UserRepository userRepository, UserMapper userMapper){
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Transactional
    public UserResponseDto createUser(CreateUserDto createUserDto){
        User user = createUserNative(userMapper.toEntityFromCreate(createUserDto));
        return userMapper.toResponse(user);
    }
    public User createUserNative(User user){
        if(userRepository.existsByLogin(user.getLogin())){
            throw new UserLoginIsAlreadyExists(user.getLogin());
        }
        return userRepository.save(user);
    }

    public void deleteUserById(long id){
       User user = userRepository.findById(id).orElseThrow(()->new UserNotFoundException(id));
       userRepository.delete(user);
    }
    public UserResponseDto updateUser(UpdateUserDto updateUserDto, String login){
        User user = userRepository.findByLogin(login).orElseThrow(()->new UserWithLoginNotFound(login));
        User updatedUser = userMapper.toEntityFromUpdate(updateUserDto, user.getRole());
        final User updateResult = userRepository.save(updatedUser);
        return userMapper.toResponse(updateResult);
    }
    public UserResponseDto rootUpdateUser(RootUpdateUserDto rootUpdateUserDto){
        userRepository.findById(rootUpdateUserDto.id()).orElseThrow(()->new UserNotFoundException(rootUpdateUserDto.id()));
        User updatedUser = userMapper.toEntityFromRootUpdate(rootUpdateUserDto);
        final User updateResult = userRepository.save(updatedUser);
        return userMapper.toResponse(updateResult);
    }
    public UserResponseDto getUserById(long id){
        User user = userRepository.findById(id).orElseThrow(()->new UserNotFoundException(id));
        return userMapper.toResponse(user);
    }
    public List<UserResponseDto> getUsers(){
        List<User> users = userRepository.findAll();
        return users.stream().map(userMapper::toResponse).toList();
    }
    public User getByLogin(String login){
        return userRepository.findByLogin(login).orElseThrow(()->new UserWithLoginNotFound(login));
    }

    public UserResponseDto getUserByLogin(String login){
        User user = userRepository.findByLogin(login).orElseThrow(()->new UserWithLoginNotFound(login));
        return userMapper.toResponse(user);
    }
}
