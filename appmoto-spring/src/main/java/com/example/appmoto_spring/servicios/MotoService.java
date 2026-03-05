package com.example.appmoto_spring.servicios;

import com.example.appmoto_spring.modelos.Mantenimiento;
import com.example.appmoto_spring.modelos.Moto;
import com.example.appmoto_spring.repositorios.MotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MotoService {

    // Le pedimos a Spring que nos inyecte el repositorio automáticamente
    @Autowired
    private MotoRepository motoRepository;

    // Método para guardar una moto (lo usaremos para importar tu JSON)
    public Moto guardarMoto(Moto moto) {
        return motoRepository.save(moto);
    }

    // Método para obtener todas las motos guardadas
    public List<Moto> obtenerTodasLasMotos() {
        return motoRepository.findAll();
    }

    // Método para buscar una moto por su matrícula
    public Moto buscarPorMatricula(String matricula) {
        return motoRepository.findById(matricula)
                .orElseThrow(() -> new RuntimeException("No se encontró la moto con matrícula: " + matricula));
    }

    public void añadirMantenimiento(String matricula, Mantenimiento nuevoMantenimiento) {
        Moto moto = buscarPorMatricula(matricula);
        moto.getMantenimientos().add(nuevoMantenimiento);
        motoRepository.save(moto); // Esto guarda la moto y el nuevo mantenimiento automáticamente
    }
}
