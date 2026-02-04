package com.doranco.security.services;

import com.doranco.security.DAO.PubDAO;
import com.doranco.security.entities.Pub;

import java.util.List;
import java.util.Optional;

public interface PubService {
    Optional<Pub>getPubById(Long id);

    Optional<List<Pub>>getAllPub(int tranche);

    Optional<Pub>createPub(PubDAO pubDao, String email);
    Optional<Pub>updatePub(Pub pubDao);

    String deletePubById(Long id, String name);
}
