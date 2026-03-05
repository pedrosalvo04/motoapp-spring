package com.example.appmoto_spring.controladores;

import com.example.appmoto_spring.modelos.Mantenimiento;
import com.example.appmoto_spring.modelos.TipoMantenimiento;
import com.example.appmoto_spring.servicios.MotoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller; // ¡CAMBIO AQUÍ! (De RestController a Controller)
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller // Usamos Controller para que devuelva una página HTML
public class MotoController {

    @Autowired
    private MotoService motoService;

    @GetMapping("/") // Cuando entres en la raíz (localhost:8080)
    public String verInicio(Model model) {
        model.addAttribute("motos", motoService.obtenerTodasLasMotos());
        return "index"; // Esto busca el archivo index.html en templates
    }


    @GetMapping("/nuevo-mantenimiento/{matricula}")
    public String mostrarFormularioMantenimiento(@PathVariable String matricula, Model model) {
        model.addAttribute("matricula", matricula);
        model.addAttribute("mantenimiento", new Mantenimiento());
        model.addAttribute("tipos", TipoMantenimiento.values());
        return "formulario-mantenimiento";
    }

    @PostMapping("/guardar-mantenimiento")
    public String guardarMantenimiento(@RequestParam String matricula, Mantenimiento mantenimiento) {
        motoService.añadirMantenimiento(matricula, mantenimiento);
        return "redirect:/"; // Al terminar, vuelve a la página principal
    }

}