package com.doranco.security.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Blob;
import java.sql.Date;
import java.sql.Timestamp;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pub {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String named;

    @Column
    private String structId;

   @ManyToOne
    private  User Player;

   //auto
    private int size;
    private Blob image;//facultetife
    private Timestamp datePublication;// need convertiseur
    private String description;
}
