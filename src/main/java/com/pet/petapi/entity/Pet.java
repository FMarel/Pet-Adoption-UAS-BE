package com.pet.petapi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "PETS_020")
public class Pet {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name="idPet")
private Integer idPet;

@Column(name="namaPet")
private String namaPet;

@Column(name="jenisPet")
private String jenisPet;

@Column(name="statusPet")
private String statusPet;

@Column(name="fotoPet")
private String fotoPet;

    public Pet() {
    }

    public Integer getIdPet() {
        return idPet;
    }

    public void setIdPet(Integer idPet) {
        this.idPet = idPet;
    }

    public String getNamaPet() {
        return namaPet;
    }

    public void setNamaPet(String namaPet) {
        this.namaPet = namaPet;
    }

    public String getJenisPet() {
        return jenisPet;
    }

    public void setJenisPet(String jenisPet) {
        this.jenisPet = jenisPet;
    }

    public String getStatusPet() {
        return statusPet;
    }

    public void setStatusPet(String statusPet) {
        this.statusPet = statusPet;
    }

    public String getFotoPet() {
        return fotoPet;
    }

    public void setFotoPet(String fotoPet) {
        this.fotoPet = fotoPet;
    }
}