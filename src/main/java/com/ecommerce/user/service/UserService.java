package com.ecommerce.user.service;

import com.ecommerce.user.dto.UserRequest;
import com.ecommerce.user.dto.UserResponse;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<UserResponse> fetchUsers();
    Optional<UserResponse> fetchUser(Long id);
    UserResponse createUser(UserRequest user);
    boolean deleteUser(Long id);
    boolean updateUser(Long id, UserRequest user);
}
