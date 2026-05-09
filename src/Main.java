package main;

import catalogo.Documentario;
import catalogo.Filme;
import catalogo.Serie;
import plataforma.Plataforma;
import usuario.PlanoAssinatura;
import usuario.Usuario;

public class Main {
    public static void main(String[] args) {

        Plataforma plataforma = new Plataforma("Zetflix");

        // ── Criando conteúdos ─────────────────────────────────
        Filme filme1 = new Filme("1", "Inception", 148, 9.2, "Ficção Científica", "Christopher Nolan", 2010);
        Filme filme2 = new Filme("2", "Interestelar", 169, 8.6, "Ficção Científica", "Christopher Nolan", 2014);
        Filme filme3 = new Filme("7", "John Wick", 101, 8.0, "Ação", "Chad Stahelski", 2014);
        Filme filme4 = new Filme("8", "Mad Max: Fury Road", 120, 8.1, "Ação", "George Miller", 2015);
        Filme filme5 = new Filme("9", "Gladiador", 155, 8.5, "Ação", "Ridley Scott", 2000);
        Filme filme6 = new Filme("10", "Batman Begins", 140, 8.2, "Ação", "Christopher Nolan", 2005);
        Filme filme7 = new Filme("11", "Tropa de Elite", 115, 8.0, "Ação", "José Padilha", 2007);
        Filme filme8 = new Filme("12", "Titanic", 195, 7.9, "Romance", "James Cameron", 1997);
        Filme filme9 = new Filme("13", "Diário de uma Paixão", 123, 7.8, "Romance", "Nick Cassavetes", 2004);
        Filme filme10 = new Filme("14", "Como Eu Era Antes de Você", 110, 7.4, "Romance", "Thea Sharrock", 2016);
        Filme filme11 = new Filme("15", "A Culpa é das Estrelas", 126, 7.7, "Romance", "Josh Boone", 2014);
        Filme filme12 = new Filme("16", "La La Land", 128, 8.0, "Romance", "Damien Chazelle", 2016);
        Filme filme13 = new Filme("17", "As Branquelas", 109, 7.0, "Comédia", "Keenen Ivory", 2004);
        Filme filme14 = new Filme("18", "Gente Grande", 102, 6.9, "Comédia", "Dennis Dugan", 2010);
        Filme filme15 = new Filme("19", "Se Beber, Não Case", 100, 7.7, "Comédia", "Todd Phillips", 2009);
        Filme filme16 = new Filme("20", "Todo Mundo em Pânico", 88, 6.2, "Comédia", "Keenen Ivory", 2000);
        Filme filme17 = new Filme("21", "Debi & Lóide", 107, 7.3, "Comédia", "Peter Farrelly", 1994);
        Filme filme18 = new Filme("22", "Matrix", 136, 8.7, "Ficção Científica", "Wachowski", 1999);
        Filme filme19 = new Filme("23", "Avatar", 162, 7.9, "Ficção Científica", "James Cameron", 2009);
        Filme filme20 = new Filme("24", "Blade Runner 2049", 164, 8.0, "Ficção Científica", "Denis Villeneuve", 2017);
        Filme filme21 = new Filme("25", "Star Wars", 121, 8.6, "Ficção Científica", "George Lucas", 1977);

        Serie serie1 = new Serie("3", "Breaking Bad", 47, 9.5, 5, 62, false, "Drama");
        Serie serie2 = new Serie("4", "Stranger Things", 50, 8.7, 4, 34, true, "Terror");
        Serie serie3 = new Serie("27", "The Boys", 60, 8.7, 4, 32, true, "Ação");
        Serie serie4 = new Serie("28", "Vikings", 50, 8.5, 6, 89, false, "Ação");
        Serie serie5 = new Serie("29", "Reacher", 55, 8.1, 2, 16, true, "Ação");
        Serie serie6 = new Serie("30", "Demolidor", 52, 8.6, 3, 39, false, "Ação");
        Serie serie7 = new Serie("31", "Arrow", 42, 7.5, 8, 170, false, "Ação");
        Serie serie8 = new Serie("32", "Bridgerton", 58, 7.3, 3, 24, true, "Romance");
        Serie serie9 = new Serie("33", "Outlander", 60, 8.4, 7, 83, true, "Romance");
        Serie serie10 = new Serie("34", "Emily em Paris", 30, 6.9, 4, 40, true, "Romance");
        Serie serie11 = new Serie("37", "Brooklyn Nine-Nine", 22, 8.4, 8, 153, false, "Comédia");
        Serie serie12 = new Serie("38", "The Office", 22, 8.9, 9, 201, false, "Comédia");
        Serie serie13 = new Serie("39", "Friends", 22, 8.9, 10, 236, false, "Comédia");
        Serie serie14 = new Serie("42", "Dark", 55, 8.7, 3, 26, false, "Ficção Científica");
        Serie serie15 = new Serie("43", "Black Mirror", 60, 8.8, 6, 27, true, "Ficção Científica");

        Documentario doc1 = new Documentario("5", "O Dilema das Redes", 94, 8.1, "Tecnologia", "Netflix");
        Documentario doc2 = new Documentario("6", "13th", 100, 8.2, "Sociedade", "Netflix");
        Documentario doc3 = new Documentario("47", "Free Solo", 100, 8.2, "Ação", "National Geographic");
        Documentario doc4 = new Documentario("48", "Senna", 106, 8.5, "Ação", "Universal");
        Documentario doc5 = new Documentario("49", "F1 Drive to Survive", 50, 8.6, "Ação", "Netflix");
        Documentario doc6 = new Documentario("50", "The Last Dance", 60, 9.1, "Ação", "ESPN");
        Documentario doc7 = new Documentario("52", "Love on the Spectrum", 45, 8.2, "Romance", "Netflix");
        Documentario doc8 = new Documentario("57", "Kevin Hart Documentary", 70, 7.3, "Comédia", "Netflix");
        Documentario doc9 = new Documentario("58", "Dave Chappelle", 65, 8.1, "Comédia", "Netflix");
        Documentario doc10 = new Documentario("62", "Cosmos", 60, 9.2, "Ficção Científica", "National Geographic");
        Documentario doc11 = new Documentario("65", "Universe", 55, 8.3, "Ficção Científica", "BBC");

        // ── Adicionando tudo ao catálogo ──────────────────────
        System.out.println("==============================");
        System.out.println("   Adicionando ao catálogo   ");
        System.out.println("==============================");
        plataforma.adicionarConteudo(filme1);  plataforma.adicionarConteudo(filme2);
        plataforma.adicionarConteudo(filme3);  plataforma.adicionarConteudo(filme4);
        plataforma.adicionarConteudo(filme5);  plataforma.adicionarConteudo(filme6);
        plataforma.adicionarConteudo(filme7);  plataforma.adicionarConteudo(filme8);
        plataforma.adicionarConteudo(filme9);  plataforma.adicionarConteudo(filme10);
        plataforma.adicionarConteudo(filme11); plataforma.adicionarConteudo(filme12);
        plataforma.adicionarConteudo(filme13); plataforma.adicionarConteudo(filme14);
        plataforma.adicionarConteudo(filme15); plataforma.adicionarConteudo(filme16);
        plataforma.adicionarConteudo(filme17); plataforma.adicionarConteudo(filme18);
        plataforma.adicionarConteudo(filme19); plataforma.adicionarConteudo(filme20);
        plataforma.adicionarConteudo(filme21);
        plataforma.adicionarConteudo(serie1);  plataforma.adicionarConteudo(serie2);
        plataforma.adicionarConteudo(serie3);  plataforma.adicionarConteudo(serie4);
        plataforma.adicionarConteudo(serie5);  plataforma.adicionarConteudo(serie6);
        plataforma.adicionarConteudo(serie7);  plataforma.adicionarConteudo(serie8);
        plataforma.adicionarConteudo(serie9);  plataforma.adicionarConteudo(serie10);
        plataforma.adicionarConteudo(serie11); plataforma.adicionarConteudo(serie12);
        plataforma.adicionarConteudo(serie13); plataforma.adicionarConteudo(serie14);
        plataforma.adicionarConteudo(serie15);
        plataforma.adicionarConteudo(doc1);  plataforma.adicionarConteudo(doc2);
        plataforma.adicionarConteudo(doc3);  plataforma.adicionarConteudo(doc4);
        plataforma.adicionarConteudo(doc5);  plataforma.adicionarConteudo(doc6);
        plataforma.adicionarConteudo(doc7);  plataforma.adicionarConteudo(doc8);
        plataforma.adicionarConteudo(doc9);  plataforma.adicionarConteudo(doc10);
        plataforma.adicionarConteudo(doc11);

        // ── Cadastrando usuários ──────────────────────────────
        System.out.println("\n==============================");
        System.out.println("   Cadastrando usuários      ");
        System.out.println("==============================");
        Usuario u1 = new Usuario("1", "João", "joao@email.com", PlanoAssinatura.PREMIUM);
        Usuario u2 = new Usuario("2", "Maria", "maria@email.com", PlanoAssinatura.STANDARD);
        Usuario u3 = new Usuario("3", "Pedro", "pedro@email.com", PlanoAssinatura.BASICO);

        plataforma.cadastrarUsuario(u1);
        plataforma.cadastrarUsuario(u2);
        plataforma.cadastrarUsuario(u3);

        // ── Exibindo catálogo ─────────────────────────────────
        System.out.println("\n==============================");
        System.out.println("      Catálogo completo      ");
        System.out.println("==============================");
        plataforma.exibirCatalogo();

        // ── Listando usuários ─────────────────────────────────
        System.out.println("\n==============================");
        System.out.println("     Usuários cadastrados    ");
        System.out.println("==============================");
        plataforma.listarUsuarios();

        // ── Reproduzindo (polimorfismo) ───────────────────────
        System.out.println("\n==============================");
        System.out.println("        Reproduzindo...      ");
        System.out.println("==============================");
        plataforma.reproduzir(u1, filme18); // Matrix
        plataforma.reproduzir(u2, serie12); // The Office
        plataforma.reproduzir(u3, doc6);    // The Last Dance

        // ── Assistindo e avaliando (apenas alguns) ────────────
        System.out.println("\n==============================");
        System.out.println("    Assistindo e avaliando   ");
        System.out.println("==============================");
        u1.assistir(filme1);  u1.avaliar(filme1, 10);  // Inception
        u1.assistir(serie3);  u1.avaliar(serie3, 9);   // The Boys
        u2.assistir(filme8);  u2.avaliar(filme8, 8);   // Titanic
        u2.assistir(serie9);  u2.avaliar(serie9, 9);   // Outlander
        u3.assistir(doc4);    u3.avaliar(doc4, 10);    // Senna
        u3.assistir(filme3);  u3.avaliar(filme3, 8);   // John Wick

        // ── Buscando títulos ──────────────────────────────────
        System.out.println("\n==============================");
        System.out.println("        Buscando título      ");
        System.out.println("==============================");
        plataforma.buscarConteudo("Matrix");
        System.out.println();
        plataforma.buscarConteudo("Cosmos");
        System.out.println();
        plataforma.buscarConteudo("Avatar");
    }
}