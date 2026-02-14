package com.cibertec.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.cibertec.model.Cita;
import com.cibertec.repository.ICitaRepository;

@Service
public class CitaServiceImpl implements ICitaService {

    private final ICitaRepository repo;

    public CitaServiceImpl(ICitaRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Cita> listarCitas() {
        return repo.findAll();
    }

    @Override
    public Cita buscarPorId(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void guardarCita(Cita cita) {
        repo.save(cita);
    }
}