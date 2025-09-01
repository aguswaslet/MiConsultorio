package com.MisConsultorios.consultorio.repositorio;

import com.MisConsultorios.consultorio.modelo.usuarios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface usuarioRepositorio extends JpaRepository<usuarios, Integer> {

    // Buscar usuario por nombre
    public usuarios findByNombreUsuario(String nombreUsuario);

    // Buscar usuario por nombre y clave
    public usuarios findByNombreUsuarioAndClaveUsuario(String nombreUsuario, String claveUsuario);
}


