package com.project.dragonverde.raza;

import com.project.dragonverde.raza.razaDTO.RazaResumenDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/razas")
public class RazaController {

    private final RazaService razaService;

    public RazaController(RazaService razaService) {
        this.razaService = razaService;
    }

    @GetMapping
    public ResponseEntity<List<RazaResumenDTO>> getAll() {
        return ResponseEntity.ok(razaService.findAll());
    }
}
