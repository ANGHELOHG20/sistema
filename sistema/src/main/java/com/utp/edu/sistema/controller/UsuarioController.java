package com.utp.edu.sistema.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.utp.edu.sistema.enums.Rol;
import com.utp.edu.sistema.model.Usuario;
import com.utp.edu.sistema.service.UsuarioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
@RequestMapping("/usuarios")
public class UsuarioController {
    
    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public String listarUsarios(Model model) {
        model.addAttribute("listaUsuarios", usuarioService.listarUsuarios());
        return "usuarios";
    }

    @GetMapping("/nuevoUsuario")
    public String formularioNuevoUsuario(Model model){
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("roles", Rol.values());
        return "formulario_usuario";
    }

    @PostMapping("/crearUsuario")
    public String crearUsuario(@ModelAttribute Usuario usuario){
        usuarioService.crearUsuario(usuario);
        return "redirect:/usuarios";
    }

    // Se pasa el idUsuario
    @GetMapping("/editarUsuario/{idUsuario}")
    public String editarUsuario(@PathVariable ("idUsuario") Integer idUsuario, Model model){
        Usuario usuario = usuarioService.ObtenerUsuarioPorId(idUsuario);
        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", Rol.values());
        return "formulario_usuario";
    }

    // Se pasa el objeto
    @PostMapping("/actualizarUsuario")
    public String actualizarUsuario(@ModelAttribute Usuario usuario){
        usuarioService.actualizarUsuario(usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/eliminarUsuario/{idUsuario}")
    public String eliminarUsuario(@PathVariable("idUsuario") Integer idUsuario){
        usuarioService.eliminarUsuario(idUsuario);
        return "redirect:/usuarios";
    }

}
