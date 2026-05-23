package com.example.app.controlador;

import com.example.app.modelo.Competicion;
import com.example.app.repositorio.CompeticionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CompeticionController {

    @Autowired
    private CompeticionRepository competicionRepository;

    // 1. Mostrar la tabla con todas las competiciones
    @GetMapping("/competiciones")
    public String listarCompeticiones(Model modelo) {
        modelo.addAttribute("competiciones", competicionRepository.findAll());
        return "lista_competiciones";
    }

    // 2. Mostrar el formulario vacío
    @GetMapping("/competiciones/nuevo")
    public String mostrarFormularioCompeticion(Model modelo) {
        modelo.addAttribute("competicion", new Competicion());
        return "formulario_competicion";
    }

    // 3. Recibir los datos del formulario y guardarlos
    @PostMapping("/competiciones/guardar")
    public String guardarCompeticion(Competicion competicion) {
        competicionRepository.save(competicion);
        return "redirect:/competiciones";
    }
}