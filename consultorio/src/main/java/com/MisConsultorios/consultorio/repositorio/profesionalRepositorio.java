package com.MisConsultorios.consultorio.repositorio;

import com.MisConsultorios.consultorio.modelo.profesional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface profesionalRepositorio extends JpaRepository<profesional, Long> {

    // Buscar un profesional por nombre
    profesional findByNombreProfesional(String nombreProfesional);

    // Buscar por nombre y clave (ejemplo para login)
    profesional findByNombreProfesionalAndIdProfesional(String nombreProfesional, int id_profesional);
}

