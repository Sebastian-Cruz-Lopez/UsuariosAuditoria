package com.example.Usuarios.Service;

import com.example.Usuarios.Model.EventoAuditoria;
import com.example.Usuarios.Model.Usuario;
import com.example.Usuarios.Repository.EventoAuditoriaRepository;
import com.example.Usuarios.Repository.UsuarioRepository;
import java.util.Date;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class EventoAuditoriaServiceImplementation implements EventoAuditoriaService {

    private final EventoAuditoriaRepository auditoriaRepository;
    private final UsuarioRepository usuarioRepository;

    public EventoAuditoriaServiceImplementation(EventoAuditoriaRepository auditoriaRepository,
            UsuarioRepository usuarioRepository) {
        this.auditoriaRepository = auditoriaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public List<EventoAuditoria> getAllEventos() {
        return auditoriaRepository.findAllByOrderByIdAuditoriaAsc();
    }

    @Override
    public EventoAuditoria registrarEvento(String tipoEvento, Integer idUsuario, String descripcion) {
        EventoAuditoria evento = new EventoAuditoria();

        // Buscar el usuario por id
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado para auditoría"));

        evento.setTipoEvento(tipoEvento);
        evento.setDescripcion(descripcion);
        evento.setFecha(new Date());
        evento.setUsuario(usuario);

        return auditoriaRepository.save(evento);
    }
}
