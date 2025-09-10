package com.example.taller1.controllers;

import com.example.taller1.model.Tournament;
import com.example.taller1.service.TournamentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

@Controller
@RequestMapping("/tournaments")
public class TournamentController {
    private final TournamentService service;

    public TournamentController(TournamentService service) {
        this.service = service;
    }

    @GetMapping("/inicio")
    public String inicio() { return "tournaments/inicio"; }

    @GetMapping("/nuevo")
    public String nuevoForm(Model model) {
        model.addAttribute("tournament", new Tournament());
        return "tournaments/form";
    }

    @PostMapping
    public String crear(@ModelAttribute("tournament") @Valid Tournament incoming,
                        BindingResult bindingResult,
                        @RequestParam(value = "startDateStr", required = false) String startDateStr,
                        @RequestParam(value = "endDateStr", required = false) String endDateStr,
                        Model model) {
        try {
            if (startDateStr != null && !startDateStr.isBlank()) {
                incoming.setStartDate(LocalDate.parse(startDateStr));
            }
            if (endDateStr != null && !endDateStr.isBlank()) {
                incoming.setEndDate(LocalDate.parse(endDateStr));
            }
        } catch (DateTimeParseException e) {
            bindingResult.rejectValue("startDate", "invalid", "Fechas inválidas");
        }

        if (incoming.getEndDate() != null && incoming.getStartDate() != null
                && incoming.getEndDate().isBefore(incoming.getStartDate())) {
            bindingResult.rejectValue("endDate", "invalid", "La fecha fin no puede ser antes que la fecha inicio");
        }
        if (bindingResult.hasErrors()) { return "tournaments/form"; }

        service.save(incoming);
        model.addAttribute("mensaje", "Elemento creado satisfactoriamente");
        model.addAttribute("id", incoming.getId());
        return "tournaments/success";
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("tournaments", service.findAll());
        return "tournaments/index";
    }

    @GetMapping("/{id}")
    public String ver(@PathVariable Integer id, Model model) {
        Tournament t = service.findById(id).orElse(null);
        if (t == null) {
            model.addAttribute("mensaje", "No existe el elemento");
            return "tournaments/success";
        }
        model.addAttribute("tournament", t);
        return "tournaments/show";
    }

    @PostMapping("/{id}/borrar")
    public String borrar(@PathVariable Integer id) {
        service.deleteById(id);
        return "redirect:/tournaments";
    }
}
