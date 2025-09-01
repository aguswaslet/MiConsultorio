package com.MisConsultorios.consultorio.servicio;

import com.MisConsultorios.consultorio.modelo.profesional;
import com.MisConsultorios.consultorio.repositorio.profesionalRepositorio;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class profesionalServicio {

    private final profesionalRepositorio profesionalRepositorio;

    // Inyección de dependencias por constructor
    public profesionalServicio(profesionalRepositorio pR) {
        this.profesionalRepositorio = pR;
    }

    // Listar todos los profesionales
    public List<profesional> listarProfesionales() {
        return profesionalRepositorio.findAll();
    }

    // Guardar un nuevo profesional o actualizar uno existente
    public profesional guardarProfesional(profesional profesional) {
        return profesionalRepositorio.save(profesional);
    }

    // Buscar profesional por nombre
    public profesional buscarPorNombre(String nombre) {
        return profesionalRepositorio.findByNombreProfesional(nombre);
    }

    public void eliminarProfesional(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
