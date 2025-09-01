package com.MisConsultorios.consultorio.controlador;

import org.springframework.ui.Model;     // ✅ este es el correcto
import com.MisConsultorios.consultorio.servicio.usuarioServicio;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class webControlador {    
    @GetMapping("/")
    public String index(Model model) {
        return "index"; // busca templates/index.html
    }
    
    
    @GetMapping("/inicio")
    public String mostrarInicio() {
        return "inicio";
    }
}
