package com.example.appmoto_spring.repositorios;

import com.example.appmoto_spring.modelos.Moto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MotoRepository extends JpaRepository<Moto, String> {
    // String es el tipo de dato de tu @Id (la matrícula)
}