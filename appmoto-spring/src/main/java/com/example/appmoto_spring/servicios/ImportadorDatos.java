package com.example.appmoto_spring.servicios;

import com.example.appmoto_spring.modelos.Mantenimiento;
import com.example.appmoto_spring.modelos.Moto;
import com.example.appmoto_spring.modelos.SeguroMoto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.File;
import java.time.LocalDate;
import java.util.List;

@Component
public class ImportadorDatos implements CommandLineRunner {

    @Autowired
    private MotoService motoService;

    // Jackson: La herramienta que usa Spring para leer JSON automáticamente
    private ObjectMapper objectMapper = new ObjectMapper().registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());

    @Override
    public void run(String... args) throws Exception {
        File archivoJson = new File("datosMoto.json");

        if (!archivoJson.exists()) {
            System.out.println("➡️ No se encontró datosMoto.json. (Ignora este mensaje si ya lo importaste).");
            return;
        }

        System.out.println("⏳ ¡Archivo datosMoto.json encontrado! Iniciando migración a base de datos...");

        try {
            // 1. Leemos el JSON antiguo con el "molde" que hemos creado abajo
            MotoAntiguaDTO datosAntiguos = objectMapper.readValue(archivoJson, MotoAntiguaDTO.class);

            // 2. Creamos la nueva Entidad Moto
            Moto nuevaMoto = new Moto();
            nuevaMoto.setMatricula(datosAntiguos.matricula);
            nuevaMoto.setBastidor(datosAntiguos.bastidor);
            nuevaMoto.setKilometraje(datosAntiguos.kilometraje);
            nuevaMoto.setFechaMatriculacion(datosAntiguos.fechaMatriculacion);
            nuevaMoto.setFechaItv(datosAntiguos.fechaItv);
            nuevaMoto.setSeguro(datosAntiguos.seguro);

            // 3. Unificamos tus dos listas antiguas en la nueva lista única de la base de datos
            if (datosAntiguos.mantenimientosProgramados != null) {
                for (Mantenimiento m : datosAntiguos.mantenimientosProgramados) {
                    m.setRealizado(false); // Aún no están hechos
                    nuevaMoto.getMantenimientos().add(m);
                }
            }

            if (datosAntiguos.historialMantenimiento != null) {
                for (Mantenimiento m : datosAntiguos.historialMantenimiento) {
                    m.setRealizado(true); // Ya están hechos
                    nuevaMoto.getMantenimientos().add(m);
                }
            }

            // 4. ¡Guardamos todo en la base de datos local!
            motoService.guardarMoto(nuevaMoto);

            System.out.println("✅ ¡Migración completada con éxito!");

            // Renombramos el archivo para que no intente importarlo de nuevo cada vez que enciendas la app
            archivoJson.renameTo(new File("datosMoto_importado_con_exito.json"));

        } catch (Exception e) {
            System.err.println("❌ Hubo un error al importar los datos: " + e.getMessage());
        }
    }

    // --- CLASE TEMPORAL (MOLDE) PARA LEER TU JSON ANTIGUO ---
    static class MotoAntiguaDTO {
        public String matricula;
        public String bastidor;
        public int kilometraje;
        public LocalDate fechaMatriculacion;
        public LocalDate fechaItv;
        public SeguroMoto seguro;
        public List<Mantenimiento> mantenimientosProgramados;
        public List<Mantenimiento> historialMantenimiento;
    }
}