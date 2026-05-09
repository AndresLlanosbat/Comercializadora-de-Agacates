
package com.aguacates.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.aguacates.model.Usuario;

public interface
UsuarioRepository extends JpaRepository<Usuario, Long> {

    Usuario findByCorreo(String correo);
}
