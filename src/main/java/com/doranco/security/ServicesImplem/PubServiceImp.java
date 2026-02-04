package com.doranco.security.ServicesImplem;

import com.doranco.security.DAO.PubDAO;
import com.doranco.security.entities.Pub;
import com.doranco.security.entities.User;
import com.doranco.security.repositories.PubRepository;
import com.doranco.security.services.PubService;
import com.doranco.security.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class PubServiceImp implements PubService {
    @Autowired
    PubRepository pubRepository;

    @Autowired
    UserService userService;


    @Override
    public Optional<Pub> getPubById(Long id) {
        return pubRepository.findById(id);
    }

    @Override
    public Optional<List<Pub>> getAllPub(int tranche) {
        Pageable pageable = PageRequest.of(tranche, tranche+5); // Page 0 avec 5 résultats
       return   Optional.of(pubRepository.findLimitedUsers(pageable).getContent());
    }

    @Override
    public Optional<Pub> createPub(PubDAO pubDao, String email) {
        Pub pub =new Pub();
        Optional<User> user = userService.getUserByEmail(email);
        if(user.isPresent()) {
            pub.setNamed(pubDao.getNamed());
            pub.setDescription(pubDao.getDescription());
            pub.setStructId(pubDao.getStructId());
            pub.setSize(pubDao.getSize());
            pub.setDatePublication(Timestamp.from(Instant.now()));
            pub.setPlayer(user.get());
        }else{
            return Optional.empty();
        }
        return Optional.of(pubRepository.save(pub));
    }

    @Override
    public Optional<Pub> updatePub(Pub pubDao) {
        return Optional.of(pubRepository.save(pubDao));
    }

    @Override
    public String deletePubById(Long id, String name) {
        Optional<Pub> o =pubRepository.findById(id);
        if (o.isPresent()){
            pubRepository.delete(o.get());
            return "ok";}
        else return "OBJ not foud";
    }
}
