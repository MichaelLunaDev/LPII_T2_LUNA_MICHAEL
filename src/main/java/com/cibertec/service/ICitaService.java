package com.cibertec.service;
import java.util.List;
import com.cibertec.model.Cita;

public interface ICitaService {
    List<Cita> listarCitas();
    Cita buscarPorId(Integer id);
    void guardarCita(Cita cita);
}