package catalogo;

import java.util.ArrayList;
import java.util.List;

public class Catalogo {
    private List<Conteudo> conteudos;

    public Catalogo() {
        this.conteudos = new ArrayList<>();
    }

    public void adicionarConteudo(Conteudo c) {
        conteudos.add(c);
        System.out.println(c.getTitulo() + " adicionado ao catálogo.");
    }

    public void buscarPorTitulo(String titulo) {
        boolean encontrou = false;

        for (Conteudo c : conteudos) {
            if (c.getTitulo().equalsIgnoreCase(titulo)) {
                c.exibirDetalhes();
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum conteúdo encontrado com o título: " + titulo);
        }
    }

    public void listarTodos() {
        if (conteudos.isEmpty()) {
            System.out.println("Catálogo vazio.");
            return;
        }
        for (Conteudo c : conteudos) {
            c.exibirDetalhes();
            System.out.println();
        }
    }

    public List<Conteudo> getConteudos() {
        return conteudos;
    }
}