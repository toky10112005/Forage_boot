package com.example.Forage.service;

import com.example.Forage.repository.PersonneRepository;
import com.example.Forage.model.PersonneModel;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PersonneService {
    private final PersonneRepository personneRepository;

    public PersonneService(PersonneRepository personneRepository) {
        this.personneRepository = personneRepository;
    }

    public List<PersonneModel> getAllPersonnes() {
        return personneRepository.findAll();
    }

    public PersonneModel createPersonne(PersonneModel personne) {
        return personneRepository.save(personne);
    }

    public boolean findByUsername(String username) {
        List<PersonneModel> personnes = personneRepository.findAll();
        for (PersonneModel p : personnes) {
            if (p.getNom().equals(username)) {
                return true;
            }
        }
        return false;
    }
    
}
