package com.doranco.security.repositories;

import com.doranco.security.entities.Pub;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
@Repository
public interface PubRepository extends JpaRepository<Pub, Long> {
    @Query("SELECT u.named,u.structId,u.size,u.description,u.image,u.datePublication, u.Player.ui FROM Pub u")
    Page<Pub> findLimitedUsers(Pageable pageable);
}


