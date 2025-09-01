
package com.MisConsultorios.consultorio.controlador;

import com.MisConsultorios.consultorio.modelo.usuarios;
import com.MisConsultorios.consultorio.servicio.usuarioServicio;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class usuarioControlador {
    private final usuarioServicio usuarioServicio;

    public usuarioControlador(usuarioServicio uS) {
        this.usuarioServicio = uS;
    }

    @GetMapping("/listarUsuarios")
    public String listarUsuarios(Model model) {
        // Los carga en el modelo para Thymeleaf
        model.addAttribute("usuarios", usuarioServicio.listarUsuarios());
        
        // Retorna la vista listaUsuarios.html
        return "listaUsuarios";
    }
    
    // GET: listar todos
    public List<usuarios> listar() {
        return usuarioServicio.listarUsuarios();
    }

    // POST: guardar nuevo
    @PostMapping
    public usuarios guardar(@RequestBody usuarios usuario) {
        return usuarioServicio.guardarUsuario(usuario);
    }

   
    // GET: buscar por nombre
    @PostMapping("/{nombre}")
    @ResponseBody
    public usuarios buscarPorNombre(@PathVariable String nombre) {
        return usuarioServicio.buscarPorNombre(nombre);
    }
    
    
}
