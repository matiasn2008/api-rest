package com.example.apirest.Service;

import com.example.apirest.Persona;
import com.example.apirest.repository.PersonaRepository;
import com.example.apirest.service.PersonaService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PersonaServiceTest {

    @Mock
    private PersonaRepository personaRepository;

    @InjectMocks
    private PersonaService personaService;

    @Test
    void listar_debeRetornarListaDePersonas() {
        // Arrange
        Persona persona = new Persona();
        persona.setNombre("Juan");

        when(personaRepository.findAll()).thenReturn(List.of(persona));

        // Act
        List<Persona> resultado = personaService.listar();

        // Assert
        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).getNombre()).isEqualTo("Juan");
    }
}