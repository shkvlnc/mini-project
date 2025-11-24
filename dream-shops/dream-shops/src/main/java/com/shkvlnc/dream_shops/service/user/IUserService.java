package com.shkvlnc.dream_shops.service.user;

//import com.dailycodework.dreamshops.dto.UserDto;



import com.shkvlnc.dream_shops.dto.UserDto;
import com.shkvlnc.dream_shops.model.User;
import com.shkvlnc.dream_shops.request.CreateUserRequest;
import com.shkvlnc.dream_shops.request.UserUpdateRequest;

public interface IUserService {

    User getUserById(Long userId);
    User createUser(CreateUserRequest request);
    User updateUser(UserUpdateRequest request, Long userId);
    void deleteUser(Long userId);

    UserDto convertUserToDto(User user);

    User getAuthenticatedUser();

//    UserDto convertUserToDto(User user);

//    User getAuthenticatedUser();
}
