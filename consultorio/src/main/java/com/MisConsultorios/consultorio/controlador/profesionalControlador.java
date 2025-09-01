package com.MisConsultorios.consultorio.controlador;

import com.MisConsultorios.consultorio.modelo.profesional;
import com.MisConsultorios.consultorio.servicio.profesionalServicio;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.List;

@Controller
public class profesionalControlador {

    private final profesionalServicio profesionalServicio;

    public profesionalControlador(profesionalServicio pS) {
        this.profesionalServicio = pS;
    }

    // GET: listar todos en la vista Thymeleaf
    @GetMapping("/listarProfesionales")
    public String listarProfesionales(Model model) {
        model.addAttribute("profesionales", profesionalServicio.listarProfesionales());
        return "listaProfesionales"; // la vista HTML
    }

    // GET: devolver lista en formato JSON
    @GetMapping("/api/profesionales")
    @ResponseBody
    public List<profesional> listar() {
        return profesionalServicio.listarProfesionales();
    }

    // POST: guardar nuevo profesional (JSON o formulario)
    @PostMapping("/nuevoProfesional")
    public String guardar(@RequestParam String nombreProfesional,
                                   @RequestParam String apellidoProfesional,
                                   @RequestParam String telefonoProfesional,
                                   @RequestParam String dniProfesional
                                   ) {

        profesional nuevo = new profesional();
        nuevo.setNombreProfesional(nombreProfesional);
        nuevo.setApellidoProfesional(apellidoProfesional);
        nuevo.setTelefonoProfesional(telefonoProfesional);
        nuevo.setDniProfesional(dniProfesional);

        this.profesionalServicio.guardarProfesional(nuevo);
        
       return "redirect:/listarProfesionales"; // tras registrarse, va al login
    }
    

    // GET: buscar por nombre (puede ser útil)
    @GetMapping("/api/profesionales/{nombre}")
    @ResponseBody
    public profesional buscarPorNombre(@PathVariable String nombre) {
        return profesionalServicio.buscarPorNombre(nombre);
    }

    // DELETE: eliminar por id
    @DeleteMapping("/api/profesionales/{id}")
    @ResponseBody
    public void eliminar(@PathVariable int id) {
        profesionalServicio.eliminarProfesional(id);
    }

    // PUT: actualizar profesional
    @PutMapping("/api/profesionales/{id}")
    @ResponseBody
    public profesional actualizar(@PathVariable int id, @RequestBody profesional prof) {
        prof.setIdProfesional(id);
        return profesionalServicio.guardarProfesional(prof);
    }
}
