package com.example.tpgrapheql.dtos;


import com.example.tpgrapheql.enums.Genre;

public record EtudiantDTO (
     String nom,
     String prenom,
     Genre genre)

{}

