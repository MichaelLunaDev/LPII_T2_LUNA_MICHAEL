package com.cibertec.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cibertec.model.Cita;

@Repository
public interface ICitaRepository extends JpaRepository<Cita, Integer> {
}