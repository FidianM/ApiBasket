package com.umg.basket;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inscripciones")
@CrossOrigin(origins = "*")
public class InscripcionController {

    private final InscripcionRepository repository;

    public InscripcionController(InscripcionRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<InscripcionBasket> listar() {
        return repository.findAll();
    }

    @PostMapping
    public InscripcionBasket inscribir(@RequestBody InscripcionBasket inscripcion) {
        return repository.save(inscripcion);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}