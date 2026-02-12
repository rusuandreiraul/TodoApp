package com.example.ToDoApp.Utilizator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UtilizatorService {

    private final UtilizatorRepository utilizatorRepository;

    @Autowired
    public UtilizatorService(UtilizatorRepository utilizatorRepository) {
        this.utilizatorRepository = utilizatorRepository;
    }

    public Utilizator getUser(String username,String password){
         return utilizatorRepository.findByUsernameAndPassword(username, password).orElse(null);
    }

    public void addUser(Utilizator user) {
        utilizatorRepository.save(user);
    }
}
