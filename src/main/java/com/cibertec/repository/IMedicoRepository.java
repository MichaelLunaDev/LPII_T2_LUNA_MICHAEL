package com.cibertec.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cibertec.model.Medico;

@Repository
public interface IMedicoRepository extends JpaRepository<Medico, Integer> {
}