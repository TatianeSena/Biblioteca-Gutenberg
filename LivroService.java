package br.com.alura.screenmacth;
package com.exemplo.catalogo.service;

import com.exemplo.catalogo.model.Autor;
import com.exemplo.catalogo.model.Livro;
import com.exemplo.catalogo.repository.LivroRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class LivroService {
    private final LivroRepository livroRepository;
    private final ObjectMapper mapper = new ObjectMapper();
    private final HttpClient client = HttpClient.newHttpClient();

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public Livro buscarLivroPorTitulo(String titulo) {
        try {
            String url = "https://gutendex.com/books?search=" + titulo.replace(" ", "%20");
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            JsonNode root = mapper.readTree(response.body());

            JsonNode primeiroLivro = root.get("results").get(0);
            String tituloLivro = primeiroLivro.get("title").asText();
            String idioma = primeiroLivro.get("languages").get(0).asText();
            int downloads = primeiroLivro.get("download_count").asInt();

            JsonNode autorNode = primeiroLivro.get("authors").get(0);
            Autor autor = new Autor(
                    autorNode.get("name").asText(),
                    autorNode.get("birth_year").isNull() ? null : autorNode.get("birth_year").asInt(),
                    autorNode.get("death_year").isNull() ? null : autorNode.get("death_year").asInt()
            );

            Livro livro = new Livro(tituloLivro, idioma, downloads, autor);
            livroRepository.save(livro);
            return livro;

        } catch (Exception e) {
            System.out.println("Erro ao buscar livro: " + e.getMessage());
            return null;
        }
    }

    public void listarLivros() {
        livroRepository.findAll().forEach(System.out::println);
    }
}

