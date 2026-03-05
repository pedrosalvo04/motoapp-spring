package com.example.appmoto_spring.repositorios;

import com.example.appmoto_spring.modelos.Mantenimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MantenimientoRepository extends JpaRepository<Mantenimiento, Long> {
    // Long es el tipo de dato de tu @Id (el id autogenerado)
}