package com.example.Usuarios.Service;

import com.example.Usuarios.Model.EventoAuditoria;
import java.util.List;
public interface EventoAuditoriaService {

    List<EventoAuditoria> getAllEventos();

    EventoAuditoria registrarEvento(String tipoEvento, Integer idUsuario, String descripcion);

}
