package com.example.tpgrapheql.repositories;

import com.example.tpgrapheql.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EtudiantRepository extends JpaRepository<Etudiant, Integer> {
}
