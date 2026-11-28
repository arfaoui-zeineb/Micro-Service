package com.awd.candidat.dto;

/**
 * Atelier OpenFeign : DTO qui transporte les donnees du microservice Job vers Candidat.
 * Les attributs correspondent aux proprietes JSON de JobResponse.
 * Cette classe n'est pas persitee dans la base de donnees de Candidat.
 */
public class JobDTO {

    private Long id;
    private String name;
    private boolean available;

    public JobDTO() {
    }

    public JobDTO(Long id, String name, boolean available) {
        this.id = id;
        this.name = name;
        this.available = available;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
