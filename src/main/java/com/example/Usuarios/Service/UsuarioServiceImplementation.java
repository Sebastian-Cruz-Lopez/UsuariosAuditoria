package com.example.Usuarios.Service;

import com.example.Usuarios.Model.Usuario;
import com.example.Usuarios.Repository.UsuarioRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioServiceImplementation implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final EventoAuditoriaService auditoriaService;
    private final PasswordEncoder passwordEncoder;

    public UsuarioServiceImplementation(UsuarioRepository usuarioRepository, EventoAuditoriaService auditoriaService, PasswordEncoder passwordEncoder1) {
        this.usuarioRepository = usuarioRepository;
        this.auditoriaService = auditoriaService;
        this.passwordEncoder = passwordEncoder1;
    }

    @Override
    public List<Usuario> getAllUsuarios(String rol, Integer activo) {
        if (rol != null && activo != null) {
            return usuarioRepository.findByRolAndActivoOrderByIdUsuarioAsc(rol, activo);
        } else if (rol != null) {
            return usuarioRepository.findByRolOrderByIdUsuarioAsc(rol);
        } else if (activo != null) {
            return usuarioRepository.findByActivoOrderByIdUsuarioAsc(activo);
        } else {
            return usuarioRepository.findAllByOrderByIdUsuarioAsc();
        }
    }

    @Override
    public Optional<Usuario> getUsuarioById(Integer idUsuario) {
        return usuarioRepository.findById(idUsuario);
    }

    @Override
    public Usuario createUsuario(Usuario usuario) {
        //Antes de guardar el registro se encripta la contraseña
        usuario.setContraseña(passwordEncoder.encode(usuario.getContraseña()));

        if (usuario.getFechaRegistro() == null) {
            usuario.setFechaRegistro(LocalDateTime.now());
        }

        Usuario nuevo = usuarioRepository.save(usuario);
        auditoriaService.registrarEvento("CREACION", nuevo.getIdUsuario(), "Se creó el usuario: " + nuevo.getCorreo());
        return nuevo;
    }

    @Override
    public Usuario updateUsuario(Integer idUsuario, Usuario usuario) {
        return usuarioRepository.findById(idUsuario).map(existing -> {
            existing.setNombre(usuario.getNombre());
            existing.setCorreo(usuario.getCorreo());
            existing.setRol(usuario.getRol());
            existing.setActivo(usuario.getActivo());

            // Verificar si la contraseña fue modificada
            if (usuario.getContraseña() != null && !usuario.getContraseña().isBlank()) {
                // Evitar volver a cifrar si la contraseña ya es igual
                if (!passwordEncoder.matches(usuario.getContraseña(), existing.getContraseña())) {
                    existing.setContraseña(passwordEncoder.encode(usuario.getContraseña()));
                }
            }

            Usuario actualizado = usuarioRepository.save(existing);
            auditoriaService.registrarEvento("ACTUALIZACION", actualizado.getIdUsuario(), "Se actualizó el usuario: " + actualizado.getCorreo());
            return actualizado;
        }).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    @Override
    public void deleteUsuario(Integer idUsuario) {
        usuarioRepository.findById(idUsuario).ifPresent(usuario -> {
            usuario.setActivo(0); // desactivación lógica
            usuarioRepository.save(usuario);
            auditoriaService.registrarEvento("ELIMINACION", usuario.getIdUsuario(), "Se desactivó el usuario: " + usuario.getCorreo());
        });
    }

    @Override
    public void updateActivo(Usuario usuario) {
        usuarioRepository.save(usuario);
    }

    @Override
    public Optional<Usuario> getUsuarioByUsername(String username) {
        return Optional.ofNullable(usuarioRepository.findByCorreo(username));
    }

}
