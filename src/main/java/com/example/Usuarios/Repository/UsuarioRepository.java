package com.example.Usuarios.Repository;

import com.example.Usuarios.Model.Usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    List<Usuario> findByRol(String Rol);

    List<Usuario> findByActivo(Integer Activo);

    List<Usuario> findByRolAndActivo(String Rol, Integer Activo);

    Usuario findByCorreo(String Correo);

    List<Usuario> findAllByOrderByIdUsuarioAsc();

    List<Usuario> findAllByOrderByIdUsuarioDesc();

    List<Usuario> findByRolOrderByIdUsuarioAsc(String Rol);

    List<Usuario> findByActivoOrderByIdUsuarioAsc(Integer Activo);

    List<Usuario> findByRolAndActivoOrderByIdUsuarioAsc(String Rol, Integer Activo);

}
