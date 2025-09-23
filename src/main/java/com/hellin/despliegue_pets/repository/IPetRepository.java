package com.hellin.despliegue_pets.repository;

import com.hellin.despliegue_pets.Entity.pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPetRepository extends JpaRepository<pet, Long> {
    
}