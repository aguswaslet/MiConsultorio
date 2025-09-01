
package com.MisConsultorios.consultorio.servicio;

import com.MisConsultorios.consultorio.modelo.usuarios;
import com.MisConsultorios.consultorio.repositorio.usuarioRepositorio;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class usuarioServicio {
    private final usuarioRepositorio usuarioRepositorio;

    public usuarioServicio(usuarioRepositorio uR) {
        this.usuarioRepositorio = uR;
    }

    public List<usuarios> listarUsuarios() {
        return usuarioRepositorio.findAll();
    }

    public usuarios guardarUsuario(usuarios usuario) {
        return usuarioRepositorio.save(usuario);
    }

    public usuarios buscarPorNombre(String nombreUsuario) {
        return usuarioRepositorio.findByNombreUsuario(nombreUsuario);
    }

    public usuarios login(String nombreUsuario, String claveUsuario) {
        return usuarioRepositorio.findByNombreUsuarioAndClaveUsuario(nombreUsuario, claveUsuario);
    }
}
