package com.example.apirest;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Direcciones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Direccion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String calle;
    private String numero;
    private String vecindario;
    private String ciudad;
    private String estado;
    private String pais;
    private String zipCode;


}

