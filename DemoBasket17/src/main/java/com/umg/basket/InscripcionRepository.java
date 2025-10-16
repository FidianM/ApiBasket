package com.umg.basket;

import org.springframework.data.jpa.repository.JpaRepository;
import com.umg.basket.InscripcionBasket;

public interface InscripcionRepository extends JpaRepository<InscripcionBasket, Long> {
}