package com.example.app.controlador;

import com.example.app.modelo.Club;
import com.example.app.repositorio.AsociacionRepository;
import com.example.app.repositorio.ClubRepository;
import com.example.app.repositorio.EntrenadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ClubController {

    @Autowired
    private ClubRepository clubRepository;
    
    // Agregamos estos dos repositorios para poder mostrarlos en el formulario
    @Autowired
    private EntrenadorRepository entrenadorRepository;
    @Autowired
    private AsociacionRepository asociacionRepository;

    @GetMapping({ "/clubes"})
    public String listarClubes(Model modelo) {
        modelo.addAttribute("clubes", clubRepository.findAll());
        return "index";
    }

    // ¡NUEVO MÉTODO! Aquí llega el usuario al hacer clic en "Agregar Nuevo Club"
    @GetMapping("/clubes/nuevo")
    public String mostrarFormulario(Model modelo) {
        // Creamos un club vacío para que el formulario lo llene
        modelo.addAttribute("club", new Club());
        // Pasamos la lista de entrenadores y asociaciones para los menús desplegables
        modelo.addAttribute("entrenadores", entrenadorRepository.findAll());
        modelo.addAttribute("asociaciones", asociacionRepository.findAll());
        return "formulario"; // Esto llamará al archivo formulario.html
    }
    
 // ¡NUEVO MÉTODO! Atrapa los datos del formulario y los guarda
    // Nota que usamos @PostMapping y no @GetMapping
    @org.springframework.web.bind.annotation.PostMapping("/clubes/guardar")
    public String guardarClub(Club club) {
        
        // Magia de Spring Boot: Guarda el club en la base de datos con una sola línea
        clubRepository.save(club);
        
        // Una vez guardado, redirecciona al usuario a la tabla principal
        return "redirect:/clubes"; 
    }
}