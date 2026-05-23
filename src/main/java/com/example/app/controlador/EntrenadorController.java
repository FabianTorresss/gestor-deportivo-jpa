package com.example.app.controlador;

import com.example.app.modelo.Entrenador;
import com.example.app.repositorio.EntrenadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EntrenadorController {

    @Autowired
    private EntrenadorRepository entrenadorRepository;

    // 1. Mostrar la tabla con todos los entrenadores
    @GetMapping("/entrenadores")
    public String listarEntrenadores(Model modelo) {
        modelo.addAttribute("entrenadores", entrenadorRepository.findAll());
        return "lista_entrenadores";
    }

    // 2. Mostrar el formulario vacío para crear uno nuevo
    @GetMapping("/entrenadores/nuevo")
    public String mostrarFormularioEntrenador(Model modelo) {
        modelo.addAttribute("entrenador", new Entrenador());
        return "formulario_entrenador";
    }

    // 3. Recibir los datos del formulario y guardarlos en la base de datos
    @PostMapping("/entrenadores/guardar")
    public String guardarEntrenador(Entrenador entrenador) {
        entrenadorRepository.save(entrenador);
        return "redirect:/entrenadores";
    }
}