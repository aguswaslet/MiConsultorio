package com.MisConsultorios.consultorio.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "profesionales")
public class profesional {
     @Id
    @Column(name = "id_profesional")
    private int idProfesional;
    
    @Column(name = "nombreProfesional")
    private String nombreProfesional;
    @Column(name = "apellidoProfesional")
    private String apellidoProfesioanl;
    @Column(name = "dniProfesional")
    private String dniProfesional;
    @Column(name = "telefonoProfesional")
    private String telefonoProfesional;

    public String getTelefonoProfesional() {
        return telefonoProfesional;
    }

    public void setTelefonoProfesional(String telefonoProfecional) {
        this.telefonoProfesional = telefonoProfecional;
    }
    
    
    public profesional() {
    }

    public int getIdProfesional() {
        return idProfesional;
    }

    public void setIdProfesional(int idProfecional) {
        this.idProfesional = idProfecional;
    }

    public String getNombreProfesional() {
        return nombreProfesional;
    }

    public void setNombreProfesional(String nombreProfecional) {
        this.nombreProfesional = nombreProfecional;
    }

    public String getApellidoProfesional() {
        return apellidoProfesioanl;
    }

    public void setApellidoProfesional(String apellidoProfecioanl) {
        this.apellidoProfesioanl = apellidoProfecioanl;
    }

    public String getDniProfesional() {
        return dniProfesional;
    }

    public void setDniProfesional(String dniProfecional) {
        this.dniProfesional = dniProfecional;
    }

    
}
