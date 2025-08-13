package br.com.alura.screenmacth;

package com.exemplo.catalogo.repository;

import com.exemplo.catalogo.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    List<Livro> findByIdioma(String idioma);
}

