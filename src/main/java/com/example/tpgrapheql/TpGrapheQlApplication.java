package com.example.tpgrapheql;

import com.example.tpgrapheql.dtos.EtudiantDTO;
import com.example.tpgrapheql.enums.Genre;
import com.example.tpgrapheql.model.Etudiant;
import com.example.tpgrapheql.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TpGrapheQlApplication implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        Etudiant et1 = Etudiant.builder()
                .nom("nom1")
                .prenom("prenom1")
                .genre(Genre.Femme)
                .build();
        etudiantRepository.save(et1);

        Etudiant et2 = Etudiant.builder()
                .nom("nom2")
                .prenom("prenom2")
                .genre(Genre.Homme)
                .build();
        etudiantRepository.save(et2);



    }
    @Autowired
    EtudiantRepository etudiantRepository;
    public static void main(String[] args) {
        SpringApplication.run(TpGrapheQlApplication.class, args);
    }

}
