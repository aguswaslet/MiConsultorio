package com.MisConsultorios.consultorio.controlador;


import com.MisConsultorios.consultorio.modelo.usuarios;
import com.MisConsultorios.consultorio.servicio.usuarioServicio;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class AuthControlador {
    private final usuarioServicio usuarioServicio;

    public AuthControlador(usuarioServicio usuarioServicio) {
        this.usuarioServicio = usuarioServicio;
    }


    @PostMapping("/procesarLogin")
    public String procesarLogin(@RequestParam String nombreUsuario,
                            @RequestParam String claveUsuario,
                            Model model) {
        usuarios u = usuarioServicio.buscarPorNombre(nombreUsuario);

        if (u != null && u.getClaveUsuario().equals(claveUsuario)) {
            return "/inicio"; // 🔹 Redirige al GET que arma el model
        } else {
            model.addAttribute("error", "Usuario o contraseña incorrectos");
            return "/login";
        }
    }

    @PostMapping("/procesarRegister")
    public String procesarRegistro(@RequestParam String nombreUsuario,
                                   @RequestParam String claveUsuario,
                                   @RequestParam int tipoUsuario) {
        usuarios nuevo = new usuarios();
        nuevo.setNombreUsuario(nombreUsuario);
        nuevo.setClaveUsuario(claveUsuario);
        nuevo.setTipoUsuario(tipoUsuario);

        usuarioServicio.guardarUsuario(nuevo);

        return "/login"; // tras registrarse, va al login
    }
    
    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }
    
    // Register
    @GetMapping("/register")
    public String mostrarRegistro() {
        return "register";
    }
    
}
