package com.hellin.despliegue_pets.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class pet {
    
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    
    private Long id;
    public String name;
    public LocalDate born;
    private String chip;
    public String category;
    public boolean adopt;


    public pet() {

    }

    /** 
     * @return Long
     */
    public Long getId() {
        return id;
    }
    /** 
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }
    /** 
     * @return String
     */
    public String getName() {
        return name;
    }
    /** 
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }
    /** 
     * @return LocalDate
     */
    public LocalDate getBorn() {
        return born;
    }
    /** 
     * @param born
     */
    public void setBorn(LocalDate born) {
        this.born = born;
    }
    /** 
     * @return String
     */
    public String getChip() {
        return chip;
    }
    /** 
     * @param chip
     */
    public void setChip(String chip) {
        this.chip = chip;
    }
    /** 
     * @return String
     */
    public String getCategory() {
        return category;
    }
    /** 
     * @param category
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /** 
     * @return boolean
     */
    public boolean isAdopt() {
        return adopt;
    }

    /** 
     * @param adopt
     */
    public void setAdopt(boolean adopt) {
        this.adopt = adopt;
    }

    
}