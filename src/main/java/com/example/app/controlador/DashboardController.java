package com.example.app.controlador;

import com.example.app.repositorio.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    // Importamos TODOS los repositorios
    @Autowired private ClubRepository clubRepository;
    @Autowired private EntrenadorRepository entrenadorRepository;
    @Autowired private JugadorRepository jugadorRepository;
    @Autowired private AsociacionRepository asociacionRepository;
    @Autowired private CompeticionRepository competicionRepository;

    // Esta será nuestra página de inicio principal
    @GetMapping({"/", "/dashboard"})
    public String mostrarDashboard(Model modelo) {
        // Pasamos todas las listas de la base de datos a la vista
        modelo.addAttribute("clubes", clubRepository.findAll());
        modelo.addAttribute("entrenadores", entrenadorRepository.findAll());
        modelo.addAttribute("jugadores", jugadorRepository.findAll());
        modelo.addAttribute("asociaciones", asociacionRepository.findAll());
        modelo.addAttribute("competiciones", competicionRepository.findAll());
        
        return "dashboard"; // Llama al archivo dashboard.html
    }
}