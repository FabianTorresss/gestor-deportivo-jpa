package com.example.app.controlador;

import com.example.app.modelo.Jugador;
import com.example.app.repositorio.ClubRepository;
import com.example.app.repositorio.JugadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class JugadorController {

    @Autowired
    private JugadorRepository jugadorRepository;

    @Autowired
    private ClubRepository clubRepository;

    // 1. Ver lista de jugadores
    @GetMapping("/jugadores")
    public String listarJugadores(Model modelo) {
        modelo.addAttribute("jugadores", jugadorRepository.findAll());
        return "lista_jugadores";
    }

    // 2. Ver formulario (enviamos la lista de clubes para el menú desplegable)
    @GetMapping("/jugadores/nuevo")
    public String mostrarFormularioJugador(Model modelo) {
        modelo.addAttribute("jugador", new Jugador());
        modelo.addAttribute("clubes", clubRepository.findAll());
        return "formulario_jugador";
    }

    // 3. Guardar en la base de datos
    @PostMapping("/jugadores/guardar")
    public String guardarJugador(Jugador jugador) {
        jugadorRepository.save(jugador);
        return "redirect:/jugadores";
    }
}