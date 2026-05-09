
package com.aguacates.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aguacates.model.Rol;
import com.aguacates.model.Usuario;
import com.aguacates.repository.RolRepository;
import com.aguacates.repository.UsuarioRepository;

@Service
public class AuthService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;

    public String registrar(Usuario usuario){

        Rol rol = rolRepository.findById(2L).orElse(null);

        usuario.setRol(rol);

        usuarioRepository.save(usuario);

        return "Usuario registrado correctamente";
    }

    public String login(Usuario usuario){

        Usuario usuarioEncontrado =
        usuarioRepository.findByCorreo(usuario.getCorreo());

        if(usuarioEncontrado != null &&
           usuarioEncontrado.getPassword().equals(usuario.getPassword())){

            return "Login correcto";
        }

        return "Credenciales incorrectas";
    }
}
