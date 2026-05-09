package catalogo;

import interfacee.Reproduzivel;

public class Documentario extends Conteudo implements Reproduzivel {
    private String tema;
    private String produtora;

    public Documentario(String id, String titulo, int duracao, double avaliacao, String tema, String produtora) {
        super(id, titulo, duracao, avaliacao);
        this.tema = tema;
        this.produtora = produtora;
    }

    public String getTema() {
        return tema;
    }
    public String getProdutora() {
        return produtora;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Documentário: ");
        System.out.println("Título: "    + getTitulo());
        System.out.println("Duração: "   + getDuracao() + " min");
        System.out.println("Avaliação: " + getAvaliacao());
        System.out.println("Tema: "      + tema);
        System.out.println("Produtora: " + produtora);
    }

    @Override
    public void reproduzir() {
        System.out.println("Reproduzindo documentário: " + getTitulo());
    }

    @Override
    public void pausar() {
        System.out.println("Documentário pausado: " + getTitulo());
    }
}