package com.hellin.despliegue_pets.Controller;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import  org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import  com.hellin.despliegue_pets.Entity.pet;
import com.hellin.despliegue_pets.repository.IPetRepository;

@RestController
@RequestMapping("/pet")

/**
 * En este controlador se exponen todos lo endpoints relacionados con las pets {@link pet}
 * version 1.0
 * @author Estefania Castellanos
 */

public class ControllerPets {

    private IPetRepository petRepository;
/**
 * Constructor del controlador
 * @param petRepository repositorio para consultar en la base de datos
 */

    public ControllerPets(IPetRepository petRepository){
        this.petRepository = petRepository;
    }

    /**
     * Este metodo devuelve el listado de todas las mascotas
     * @return List<pets> listado de mascotas
     */
    @GetMapping ("/listadoPets")
    public List<pet> ListadoPets(){
        return petRepository.findAll();
    }

}