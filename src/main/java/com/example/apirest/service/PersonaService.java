package com.example.apirest.service;

import com.example.apirest.dto.DireccionKey;
import com.example.apirest.dto.DireccionMasComun;
import com.example.apirest.Persona;
import com.example.apirest.repository.PersonaRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PersonaService {

    private final PersonaRepository personaRepository;

    public PersonaService(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    public Persona guardar(Persona persona) {
        return personaRepository.save(persona);
    }

    public List<Persona> listar() {
        return personaRepository.findAll();
    }

    public Optional<Persona> buscarPorId(Long id) {
        return personaRepository.findById(id);
    }

    public void eliminar(Long id) {
        personaRepository.deleteById(id);
    }
    public Persona actualizar(Long id, Persona persona) {
        personaRepository.deleteById(id);
        return persona;
    }
    public DireccionMasComun obtenerDireccionMasFrecuente(List<Persona> personas) {

        Map<DireccionKey, List<Persona>> personasPorDireccion =
                personas.stream()
                        .flatMap(persona ->
                                persona.getDirecciones()
                                        .stream()
                                        .map(dir -> Map.entry(
                                                new DireccionKey(
                                                        dir.getCalle(),
                                                        dir.getCiudad(),
                                                        dir.getPais(),
                                                        dir.getNumero()
                                                ),
                                                persona
                                        ))
                        )
                        .collect(Collectors.groupingBy(
                                Map.Entry::getKey,
                                Collectors.mapping(
                                        Map.Entry::getValue,
                                        Collectors.toList()
                                )
                        ));

        Map.Entry<DireccionKey, List<Persona>> direccionMasComun =
                personasPorDireccion.entrySet()
                        .stream()
                        .max(Comparator.comparingInt(e -> e.getValue().size()))
                        .orElseThrow(() -> new IllegalStateException("No hay direcciones"));

        return new DireccionMasComun(
                direccionMasComun.getKey(),
                direccionMasComun.getValue()
        );
    }
}
