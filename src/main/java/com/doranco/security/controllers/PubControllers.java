package com.doranco.security.controllers;

import com.doranco.security.DAO.PubDAO;
import com.doranco.security.entities.Pub;
import com.doranco.security.services.PubService;
import com.doranco.security.utils.UserRoleExtractor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.JsonParser;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("publication")
@CrossOrigin(origins = "http://localhost:3000")
public class PubControllers {
    @Autowired
    PubService pubService;

    @GetMapping("nb/{id}")
    public ResponseEntity getPublicById(@PathVariable Long id) {
        Optional<Pub> course = pubService.getPubById(id);
        if (course.isEmpty())
            return ResponseEntity.notFound().build();
        else
            return ResponseEntity.ok(course.get());
    }

    @PostMapping("create")
    @PreAuthorize("hasAuthority('USER')")
    public ResponseEntity createPub(@RequestBody PubDAO pub, Authentication authentication) {
        System.out.println(pub.getNamed()+"is now public");
      /*  if (!UserRoleExtractor.isUser(authentication))
            return new ResponseEntity("Vous n'avez pas le droit, vous devez vous connecter", HttpStatus.BAD_REQUEST);
       */ return ResponseEntity.ok(
                pubService.createPub(pub, authentication.getName())
        );
    }

    @PostMapping("update")
    @PreAuthorize("hasAuthority('USER')")
    public ResponseEntity UpdatePub(@RequestBody Pub pub, Authentication authentication) {
        if (!UserRoleExtractor.isUser(authentication))
            return new ResponseEntity("Vous n'avez pas le droit, vous devez vous connecter", HttpStatus.FORBIDDEN);
        return ResponseEntity.ok(
                pubService.updatePub(pub)
        );
    }

    @DeleteMapping("Sup")
    @PreAuthorize("hasAuthority('User')")
    public ResponseEntity DeletePub(@RequestBody Pub pub, Authentication authentication) {
        if (!UserRoleExtractor.isUser(authentication))
            return new ResponseEntity("Vous n'avez pas le droit, vous devez vous connecter", HttpStatus.FORBIDDEN);
        return ResponseEntity.ok(
                pubService.deletePubById(pub.getId(), authentication.getName())
        );
    }
    @DeleteMapping("SupA")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity DeleteAPub(@RequestBody Pub pub, String n, Authentication authentication) {
        if (!UserRoleExtractor.isUserAdmin(authentication))
            return new ResponseEntity("Vous n'avez pas le droit, vous devez vous connecter", HttpStatus.FORBIDDEN);
        return ResponseEntity.ok(
                pubService.deletePubById(pub.getId(), n)
        );
    }

    @GetMapping("getAll/{tr}")
    @CrossOrigin(origins = " http://192.168.118.23:3000")
//    @CrossOrigin(origins = " http://localhost:5173")
    public ResponseEntity getAllPub(@PathVariable int tr) {
        List<Map<String,String>> mapList=new ArrayList<>();

        return ResponseEntity.ok(
                pubService.getAllPub(tr).get()
        );
    }
}
