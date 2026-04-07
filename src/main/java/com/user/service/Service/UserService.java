package com.user.service.Service;

import com.user.service.Entity.User;
import com.user.service.Service.Impl.UserServiceImpl;

import java.util.List;

public interface UserService  {

    User saveUser(User user);


    List<User> getAllUser();


    User getUser(String userId);
}
