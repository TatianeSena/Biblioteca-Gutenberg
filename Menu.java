package br.com.alura.screenmacth;
package com.exemplo.catalogo;

import com.exemplo.catalogo.model.Livro;
import com.exemplo.catalogo.service.LivroService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class Menu implements CommandLineRunner {
    private final LivroService livroService;

    public Menu(LivroService livroService) {
        this.livroService = livroService;
    }

    @Override
    public void run(String... args) {
        Scanner sc = new Scanner(System.in);
        int opcao;
        do {
            System.out.println("\n===== Catálogo de Livros =====");
            System.out.println("1 - Buscar livro por título");
            System.out.println("2 - Listar todos os livros");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Digite o título: ");
                    String titulo = sc.nextLine();
                    Livro livro = livroService.buscarLivroPorTitulo(titulo);
                    if (livro != null) System.out.println("Livro salvo: " + livro);
                }
                case 2 -> livroService.listarLivros();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida");
            }
        } while (opcao != 0);
    }
}

