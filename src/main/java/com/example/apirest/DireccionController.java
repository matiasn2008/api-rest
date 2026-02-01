package com.example.apirest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.apirest.service.DireccionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/direcciones")
public class DireccionController {

    private final DireccionService direccionesService;

    public DireccionController(DireccionService direccionesService) {
        this.direccionesService = direccionesService;
    }

    @PostMapping
    public Direccion crear(@RequestBody Direccion direccion) {
        return direccionesService.guardar(direccion);
    }

    @GetMapping
    public List<Direccion> listar() {
        return direccionesService.listar();
    }
    @PutMapping("/{id}")
    public Direccion actualizar(
            @PathVariable Long id,
            @RequestBody Direccion direccion
    ) {
        return direccionesService.actualizar(id, direccion);
    }
    @DeleteMapping("/{id}") public void eliminar(@PathVariable Long id) { direccionesService.eliminar(id);
    }



}