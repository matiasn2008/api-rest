package com.example.apirest;

import com.example.apirest.dto.DireccionMasComun;
import com.example.apirest.service.PersonaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/personas")
public class PersonaController {

    private final PersonaService personaService;

    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;
    }

    @PostMapping
    public Persona crear(@RequestBody Persona persona) {
        return personaService.guardar(persona);
    }

    @GetMapping
    public List<Persona> listar() {
        return personaService.listar();
    }

    @PutMapping("/{id}")
    public Persona actualizar(
            @PathVariable Long id,
            @RequestBody Persona persona
    ) {
        return personaService.actualizar(id, persona);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        personaService.eliminar(id);
    }
    @GetMapping("/buscar")
    public DireccionMasComun buscar() {
        return personaService.obtenerDireccionMasFrecuente(personaService.listar());
    }
}