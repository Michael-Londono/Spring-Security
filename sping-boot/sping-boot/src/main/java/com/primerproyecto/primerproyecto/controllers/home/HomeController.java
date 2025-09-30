package com.primerproyecto.primerproyecto.controllers.home;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.primerproyecto.primerproyecto.dto.BicicletaDTO;
import com.primerproyecto.primerproyecto.services.BicicletaService;

@RestController
public class HomeController {

    private final BicicletaService bicicletaService;

    public HomeController(BicicletaService bicicletaService) {
        this.bicicletaService = bicicletaService;
    }

    @GetMapping("/")
    public List<BicicletaDTO> home() {
        return bicicletaService.obtenerBicicletas();
    }
}