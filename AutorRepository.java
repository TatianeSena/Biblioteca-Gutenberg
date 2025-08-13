package br.com.alura.screenmacth;
package com.exemplo.catalogo.repository;

import com.exemplo.catalogo.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long> {
    List<Autor> findByAnoNascimentoLessThanEqualAndAnoFalecimentoGreaterThanEqual(Integer ano, Integer ano2);
    List<Autor> findByAnoFalecimentoIsNullOrAnoFalecimentoGreaterThan(Integer ano);
}

