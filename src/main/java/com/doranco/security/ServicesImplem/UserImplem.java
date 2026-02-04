package com.doranco.security.ServicesImplem;

import com.doranco.security.DAO.UserDAO;
import com.doranco.security.entities.User;
import com.doranco.security.enums.RoleEnum;
import com.doranco.security.repositories.UserRepository;
import com.doranco.security.security.JwtService;
import com.doranco.security.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserImplem implements UserService {
    @Autowired
    UserRepository userRepository;
    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    JwtService jwtService;


    @Override
    public User createUser(User user) {
        if(this.getAllUser().isEmpty())
            user.getRoles().add(RoleEnum.ADMIN);
        else
            user.getRoles().add(RoleEnum.USER);
       String encodedPassword = passwordEncoder.encode(user.getPassword());
       user.setPassword(encodedPassword);
       return userRepository.save(user);
    }



    @Override
    public String login(String email, String password) {

        Optional<User> user = this.getUserByEmail(email);
if(user.isPresent()){
    User u=user.get();
    if (!passwordEncoder.matches(password, u.getPassword()))
        return null;
    return jwtService.generateToken(user.get(),u.getUi(),u.getHash(),user.get().getId());
}else {
    return "null";
}
    }

    @Override
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }


    @Override
    public boolean deleteUserById(Long id) {
        try {
            userRepository.deleteById(id);
            return true;
        }catch (Exception e){
            return false;
        }

    }

    @Override
    public UserDAO getMe(User user) {
        UserDAO dao=new UserDAO();
        dao.setFirstname(user.getFirstname());
        dao.setLastname(user.getLastname());
        dao.setCity(user.getCity());
        dao.setNum(user.getNum());
        dao.setCountry(user.getCountry());
        dao.setEmail(user.getEmail());
        return dao;
    }

    @Override
    public List<User> getAllUser() {
        List<User> userList= userRepository.findAll();
        return userList;
    }


    @Override
    public Optional<User> updateUserByEmail(UserDAO userDAO,String email) {
    Optional<User> u= userRepository.findByEmail(email);
      if (u.isPresent()) {
          User user=u.get();
          user.setFirstname(userDAO.getFirstname());
          user.setLastname(userDAO.getLastname());
          user.setNum(userDAO.getNum());
          user.setCity(userDAO.getCity());
          user.setCountry(userDAO.getCountry());
          userRepository.save(user);
          return u;
      }

        return Optional.empty();
    }

}
