package com.example.app.controlador;

import com.example.app.modelo.Asociacion;
import com.example.app.repositorio.AsociacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AsociacionController {

    @Autowired
    private AsociacionRepository asociacionRepository;

    // 1. Mostrar la tabla con todas las asociaciones
    @GetMapping("/asociaciones")
    public String listarAsociaciones(Model modelo) {
        modelo.addAttribute("asociaciones", asociacionRepository.findAll());
        return "lista_asociaciones";
    }

    // 2. Mostrar el formulario vacío
    @GetMapping("/asociaciones/nuevo")
    public String mostrarFormularioAsociacion(Model modelo) {
        modelo.addAttribute("asociacion", new Asociacion());
        return "formulario_asociacion";
    }

    // 3. Recibir los datos y guardarlos
    @PostMapping("/asociaciones/guardar")
    public String guardarAsociacion(Asociacion asociacion) {
        asociacionRepository.save(asociacion);
        return "redirect:/asociaciones";
    }
}