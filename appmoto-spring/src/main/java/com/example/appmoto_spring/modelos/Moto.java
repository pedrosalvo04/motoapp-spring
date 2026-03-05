package com.example.appmoto_spring.modelos;

import jakarta.persistence.*;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity

public class Moto {
    public Moto() {
    }

    @Id
    private String matricula; // La matrícula será la clave primaria

    private String bastidor;
    private int kilometraje;
    private LocalDate fechaMatriculacion;
    private LocalDate fechaItv;

    @OneToOne(cascade = CascadeType.ALL)
    private SeguroMoto seguro;

    // Aquí guardamos TODOS los mantenimientos (programados e historial)
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Mantenimiento> mantenimientos = new ArrayList<>();

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getBastidor() {
        return bastidor;
    }

    public void setBastidor(String bastidor) {
        this.bastidor = bastidor;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(int kilometraje) {
        this.kilometraje = kilometraje;
    }

    public LocalDate getFechaMatriculacion() {
        return fechaMatriculacion;
    }

    public void setFechaMatriculacion(LocalDate fechaMatriculacion) {
        this.fechaMatriculacion = fechaMatriculacion;
    }

    public LocalDate getFechaItv() {
        return fechaItv;
    }

    public void setFechaItv(LocalDate fechaItv) {
        this.fechaItv = fechaItv;
    }

    public SeguroMoto getSeguro() {
        return seguro;
    }

    public void setSeguro(SeguroMoto seguro) {
        this.seguro = seguro;
    }

    public List<Mantenimiento> getMantenimientos() {
        return mantenimientos;
    }

    public void setMantenimientos(List<Mantenimiento> mantenimientos) {
        this.mantenimientos = mantenimientos;
    }
}