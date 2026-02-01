package com.example.apirest.dto;

import com.example.apirest.Persona;

import java.util.List;

public record DireccionMasComun(
        DireccionKey direccion,
        List<Persona> personas
) {}