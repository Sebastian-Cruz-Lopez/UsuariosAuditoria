package com.example.Usuarios.Controller;

import com.example.Usuarios.Model.EventoAuditoria;
import com.example.Usuarios.Service.EventoAuditoriaService;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RequestMapping("/auditoria")
public class AuditoriaController {

    private final EventoAuditoriaService auditoriaService;

    public AuditoriaController(EventoAuditoriaService auditoriaService) {
        this.auditoriaService = auditoriaService;
    }

    @GetMapping({"", "/"})
    public String getEventos(Model model) {
        List<EventoAuditoria> eventos = auditoriaService.getAllEventos();
        model.addAttribute("eventos", eventos);
        return "auditoria"; // busca auditoria.html
    }
}