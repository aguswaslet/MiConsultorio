
package com.MisConsultorios.consultorio.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class usuarios {
    @Id
    @Column(name = "id_usuario")
    private int idUsuario;
    
    @Column(name = "nombreUsuario")
    private String nombreUsuario;
    @Column(name = "claveUsuario")
    private String claveUsuario;
    @Column(name = "tipoUsuario")
    private int tipoUsuario;

    public usuarios() {
    }
    

    public usuarios(int id_usuario, String nombreUsuario, String claveUsuario, int tipoUsuario) {
        this.idUsuario = id_usuario;
        this.nombreUsuario = nombreUsuario;
        this.claveUsuario = claveUsuario;
        this.tipoUsuario = tipoUsuario;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int id_usuario) {
        this.idUsuario = id_usuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getClaveUsuario() {
        return claveUsuario;
    }

    public void setClaveUsuario(String claveUsuario) {
        this.claveUsuario = claveUsuario;
    }

    public int getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(int tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }
    
    
}
