package com.example.tpgrapheql.controllers;

import com.example.tpgrapheql.dtos.EtudiantDTO;
import com.example.tpgrapheql.model.Etudiant;
import com.example.tpgrapheql.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class EtudiantController {
    @Autowired
    EtudiantRepository etudiantRepository;
    @QueryMapping
    public List<Etudiant> findAllEtudiants() {
        return etudiantRepository.findAll();
    }
    @QueryMapping
    public Etudiant findEtudiantById(@Argument int  id) {
        return etudiantRepository.findById(id).orElse(null);
    }
    @MutationMapping
    public Etudiant addEtudiant(@Argument EtudiantDTO etudiantDTO) {
        Etudiant etudiant = new Etudiant();
        etudiant.setNom(etudiantDTO.nom());
        etudiant.setPrenom(etudiantDTO.prenom());
        etudiant.setGenre(etudiantDTO.genre());
        return etudiantRepository.save(etudiant);
    }
}
