package com.cibertec.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.cibertec.model.Cita;
import com.cibertec.service.ICitaService;
import com.cibertec.repository.IMedicoRepository;
import com.cibertec.repository.IPacienteRepository;

import java.util.List;

@Controller
public class CitaController {

    private final ICitaService citaService;
    private final IMedicoRepository medicoRepo;
    private final IPacienteRepository pacienteRepo;

    public CitaController(ICitaService citaService, 
                          IMedicoRepository medicoRepo, 
                          IPacienteRepository pacienteRepo) {
        this.citaService = citaService;
        this.medicoRepo = medicoRepo;
        this.pacienteRepo = pacienteRepo;
    }

    @GetMapping("/consultaCita")
    public String listar(Model model) {
        model.addAttribute("listaCitas", citaService.listarCitas());
        return "consultaCita";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Integer id, Model model) {
        Cita cita = citaService.buscarPorId(id);
        model.addAttribute("cita", cita);
        model.addAttribute("medicos", medicoRepo.findAll());
        model.addAttribute("pacientes", pacienteRepo.findAll());
        return "mantenimientoCita";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Cita cita, RedirectAttributes redirect) {
        try {
            citaService.guardarCita(cita);
            redirect.addFlashAttribute("mensaje", "FUNCIONO!! La cita se actualizo correctamente.");
        } catch (Exception e) {
            redirect.addFlashAttribute("error", "Error al intentar actualizar la cita.");
        }
        return "redirect:/consultaCita";
    }
}