package com.example.expensetracker.service;

import com.example.expensetracker.dto.request.UserRequest;
import com.example.expensetracker.dto.response.UserResponse;
import com.example.expensetracker.entity.User;
import com.example.expensetracker.exception.ResourceNotFoundException;
import com.example.expensetracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    private UserResponse toResponse(User user)
    {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

    private List<UserResponse> toResponseList(List<User> user)
    {
        List<UserResponse> temp = new ArrayList<>();
        for(User u: user)
        {
            temp.add(toResponse(u));
        }
        return temp;
    }

    public UserResponse createUser(UserRequest request)
    {

        if(userRepository.existsByEmail(request.email()))
        {
            throw new IllegalArgumentException("Email already exist");
        }

        User user=new User();
        user.setName(request.name());
        user.setEmail(request.email());

        User savedUser = userRepository.save(user);

        return toResponse(savedUser);
    }

    public UserResponse getUserById(Long id)
    {
        User user = userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found"));
        return toResponse(user);
    }

    public List<UserResponse> getAllUsers()
    {
        return toResponseList(userRepository.findAll());
    }

    public UserResponse updateUser(Long id,UserRequest request)
    {
        User user = userRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("User not found"));

        if(!user.getEmail().equals(request.email()))
        {
            throw new IllegalArgumentException("Email cannot be changed");
        }

        user.setName(request.name());
        User saved = userRepository.save(user);

        return toResponse(saved);
    }

    public void deleteUser(Long id)
    {
        User user = userRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("User not found"));
        userRepository.delete(user);
    }

}
