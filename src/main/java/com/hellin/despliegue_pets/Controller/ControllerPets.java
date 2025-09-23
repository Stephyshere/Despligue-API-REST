package com.hellin.despliegue_pets.Controller;
import java.util.List;

import com.hellin.despliegue_pets.Entity.pet;
import  org.springframework.web.bind.annotation.GetMapping;
import  org.springframework.web.bind.annotation.RestController;
import com.hellin.despliegue_pets.repository.IPetRepository;

@RestController
public class ControllerPets {
    private IPetRepository petRepository;
    public ControllerPets(IPetRepository petRepository){
        this.petRepository = petRepository;
    }
    @GetMapping ("/listadoPets")
    public List<pet> ListadoPets(){
        return petRepository.findAll();
    }

}