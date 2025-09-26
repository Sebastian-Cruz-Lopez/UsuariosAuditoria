package com.example.Usuarios.Controller;

import com.example.Usuarios.Model.Usuario;
import com.example.Usuarios.Service.EventoAuditoriaService;
import com.example.Usuarios.Service.UsuarioService;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/usuariosAuditoria")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final EventoAuditoriaService auditoriaService;

    public UsuarioController(UsuarioService usuarioService, EventoAuditoriaService auditoriaService) {
        this.usuarioService = usuarioService;
        this.auditoriaService = auditoriaService;
    }

    @GetMapping("/login")
    public String Login() {
        return "Login";
    }

    @GetMapping("/acceso-denegado")
    public String accesoDenegado() {
        return "Acceso";
    }

    // GET principal
    @GetMapping({"", "/"})
    public String getAll(@RequestParam(required = false) String rol,
            @RequestParam(required = false) Integer activo,
            Model model) {
        List<Usuario> usuarios = usuarioService.getAllUsuarios(rol, activo);
        model.addAttribute("usuarios", usuarios);
        return "index";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "form";
    }

    @PostMapping("/nuevo")
    public String crearNuevo(@ModelAttribute Usuario usuario,
            RedirectAttributes redirectAttributes) {
        usuarioService.createUsuario(usuario);
        redirectAttributes.addFlashAttribute("mensaje", "Usuario creado exitosamente!");
        return "redirect:/usuariosAuditoria";
    }

    @GetMapping("/editar/{idUsuario}")
    public String mostrarFormularioEditar(@PathVariable("idUsuario") Integer idUsuario,
            Model model) {
        Usuario usuario = usuarioService.getUsuarioById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado!"));
        model.addAttribute("usuario", usuario);
        return "form";
    }

    @PostMapping("/editar/{idUsuario}")
    public String editarUsuario(@PathVariable("idUsuario") Integer idUsuario,
            @ModelAttribute Usuario usuario,
            RedirectAttributes redirectAttributes) {
        usuarioService.updateUsuario(idUsuario, usuario);
        redirectAttributes.addFlashAttribute("mensaje", "Usuario actualizado exitosamente!");
        return "redirect:/usuariosAuditoria";
    }

    @GetMapping("/eliminar/{idUsuario}")
    public String eliminarUsuario(@PathVariable("idUsuario") Integer idUsuario,
            RedirectAttributes redirectAttributes) {
        usuarioService.deleteUsuario(idUsuario);
        redirectAttributes.addFlashAttribute("mensaje", "Usuario eliminado exitosamente!");
        return "redirect:/usuariosAuditoria";
    }

    @PostMapping("/toggle/{idUsuario}")
    @ResponseBody
    public String toggleActivo(@PathVariable Integer idUsuario,
            @RequestParam Integer activo) {
        usuarioService.getUsuarioById(idUsuario).ifPresent(usuario -> {
            usuario.setActivo(activo);
            usuarioService.updateActivo(usuario);
            auditoriaService.registrarEvento(
                    "ACTUALIZACION",
                    usuario.getIdUsuario(),
                    "Se cambió el estatus del usuario: " + usuario.getCorreo() + " a " + (activo == 1 ? "ACTIVO" : "INACTIVO")
            );
        });
        return "ok";
    }

}
