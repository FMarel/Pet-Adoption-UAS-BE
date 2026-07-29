package com.pet.petapi.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "RESCUES_020")
public class Rescue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idRescue")
    private Integer idRescue;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "idPet")
    private Pet pet;

    @Column(name = "latLoc")
    private Double latLoc;

    @Column(name = "lngLoc")
    private Double lngLoc;

    @Transient
private String namaPet;

@Transient
private String jenisPet;

    public Rescue() {
    }

    public Integer getIdRescue() {
        return idRescue;
    }

    public void setIdRescue(Integer idRescue) {
        this.idRescue = idRescue;
    }

    public Pet getPet() {
        return pet;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }

    public Double getLatLoc() {
        return latLoc;
    }

    public void setLatLoc(Double latLoc) {
        this.latLoc = latLoc;
    }

    public Double getLngLoc() {
        return lngLoc;
    }

    public void setLngLoc(Double lngLoc) {
        this.lngLoc = lngLoc;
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
}