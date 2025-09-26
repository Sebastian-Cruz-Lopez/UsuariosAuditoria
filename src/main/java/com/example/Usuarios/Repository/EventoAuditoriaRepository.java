package com.example.Usuarios.Repository;

import com.example.Usuarios.Model.EventoAuditoria;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventoAuditoriaRepository extends JpaRepository<EventoAuditoria, Integer> {

    List<EventoAuditoria> findAllByOrderByIdAuditoriaAsc();

    List<EventoAuditoria> findAllByOrderByIdAuditoriaDesc();
}
