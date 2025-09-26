package com.example.Usuarios.Service;

import com.example.Usuarios.Model.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    List<Usuario> getAllUsuarios(String rol, Integer activo);

    Optional<Usuario> getUsuarioById(Integer idUsuario);

    Usuario createUsuario(Usuario usuario);

    Usuario updateUsuario(Integer idUsuario, Usuario usuario);

    void deleteUsuario(Integer idUsuario);

    void updateActivo(Usuario usuario);

    Optional<Usuario> getUsuarioByUsername(String username);

}
