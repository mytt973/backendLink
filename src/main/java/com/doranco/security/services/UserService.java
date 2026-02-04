package com.doranco.security.services;

import com.doranco.security.DAO.UserDAO;
import com.doranco.security.entities.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

   User createUser(User user);
    String login (String email, String password);

    Optional<User> getUserByEmail(String email);
    Optional<User> updateUserByEmail(UserDAO userDAO,String email);
    boolean deleteUserById(Long id);

    UserDAO getMe(User user);
    List<User> getAllUser();

}
