package com.umg.basket;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class InscripcionBasket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String carnet;
    private String facultad;
    private String fechaInscripcion = "Octubre 2025";
}