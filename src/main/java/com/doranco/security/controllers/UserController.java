package com.doranco.security.controllers;


import com.doranco.security.DAO.UserDAO;
import com.doranco.security.entities.User;
import com.doranco.security.services.UserService;
import com.doranco.security.utils.UserRoleExtractor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("user")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {
    @Autowired
    UserService userService;

    @GetMapping("getSupAll")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity getAllUserById(Authentication authentication){
        if (UserRoleExtractor.isUserAdmin(authentication)){
           return  ResponseEntity.ok(userService.getAllUser());}

    return  ResponseEntity.badRequest().build();

}

          //  return ResponseEntity.ok(getMe(authentication));

    @PreAuthorize("hasAuthority('USER')")
    @GetMapping("getMe")
    public ResponseEntity getMe(Authentication authentication){
       Optional<User> me= userService.getUserByEmail(authentication.getName());
       if (!me.isPresent()){
           return ResponseEntity.notFound().build();
       }
        return ResponseEntity.ok(userService.getMe(me.get()));
    }

    @PostMapping("update")
    @PreAuthorize("hasAuthority('USER')")
    public ResponseEntity updateUser(@RequestBody UserDAO userDAO, Authentication authentication) {
        if (!UserRoleExtractor.isUser(authentication))
            return new ResponseEntity("Vous n'avez pas le droit, vous devez vous connecter", HttpStatus.FORBIDDEN);
       Optional<User> o= userService.updateUserByEmail(userDAO, authentication.getName());
       if(o.isPresent())
        return ResponseEntity.ok(o.get());
       return  ResponseEntity.notFound().build();
    }

    @DeleteMapping("Sup")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity DeletePub(@RequestBody User user, Authentication authentication) {
        if (!UserRoleExtractor.isUser(authentication))
            return new ResponseEntity("Vous n'avez pas le droit, vous devez vous connecter", HttpStatus.FORBIDDEN);
        return ResponseEntity.ok(
                userService.deleteUserById(user.getId())
        );
    }
    @PostMapping("create-user")
    public ResponseEntity createUser (@RequestBody User user){
        return ResponseEntity.ok(
                userService.createUser(user)
        );
    }

    @PostMapping("login")
    public ResponseEntity login (@RequestBody Map<String, String> request){
        String email = request.get("email");
        String password = request.get("password");
        String str =userService.login(email,password);
        if(str==null)
            return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);

        return ResponseEntity.ok(str);
    }

}
