📚 Catálogo de Livros — Projeto Java Spring Boot
Este projeto é um Catálogo de Livros que permite buscar obras e autores a partir da API Gutendex (baseada no Project Gutenberg, uma biblioteca online gratuita com mais de 70 mil livros).
A aplicação é desenvolvida em Java (Spring Boot) e utiliza HttpClient para requisições, Jackson para processar JSON, Spring Data JPA e PostgreSQL para persistência de dados, com interação via console.

🚀 Funcionalidades
Livros
 * Buscar livro por título — Consulta a API Gutendex, obtendo o primeiro resultado e armazenando no banco de dados.
 * Listar todos os livros — Mostra todos os livros salvos no banco.

Autores
 * Listar autores — Mostra todos os autores dos livros cadastrados.
 * Listar autores vivos em determinado ano — Busca todos os autores que estavam vivos no ano informado.

Estatísticas
 * Contagem de livros por idioma — Exibe a quantidade de livros cadastrados para idiomas específicos (por exemplo, "en" e "pt").

🛠 Tecnologias Utilizadas
Java 17+
Spring Boot
Spring Data JPA
PostgreSQL
HttpClient (requisições HTTP nativas do Java)
Jackson (processamento de JSON)
Maven (gerenciamento de dependências)

📂 Estrutura de Pastas
src/main/java/com/exemplo/catalogo/
├── model/           # Entidades Livro e Autor
├── repository/      # Interfaces JPA para Livro e Autor
├── service/         # Lógica de consumo da API e persistência
├── Menu.java        # Menu interativo no console
└── Application.java # Classe principal Spring Boot

⚙️ Configuração do Ambiente
1️⃣ Pré-requisitos
Java JDK 17+
PostgreSQL
Maven
IDE (IntelliJ, Eclipse ou VS Code com extensão Java)

2️⃣ Configuração do Banco de Dados
Crie o banco no PostgreSQL:

CREATE DATABASE catalogo;

3️⃣ Configuração application.properties

spring.datasource.url=jdbc:postgresql://localhost:5432/catalogo
spring.datasource.username=postgres
spring.datasource.password=senha
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

📌 Exemplo de Uso
Buscar livro por título
Entrada:

Digite o título: Pride and Prejudice

Saída: Livro salvo: Pride and Prejudice | en | Downloads: 85000 | Autor: Jane Austen (1775 - 1817)

Listar todos os livros

Saída: Pride and Prejudice | en | Downloads: 85000 | Autor: Jane Austen (1775 - 1817)
Dom Casmurro | pt | Downloads: 12000 | Autor: Machado de Assis (1839 - 1908)

🧪 Testes
Consultas de livros com diferentes títulos.
Inserção e leitura de dados no PostgreSQL.
Consultas de autores vivos em anos específicos.
Contagem de livros por idioma.
Tratamento de erros e entradas inválidas no menu.

