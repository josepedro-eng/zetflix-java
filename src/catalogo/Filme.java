package catalogo;

import interfacee.Reproduzivel;

public class Filme extends Conteudo implements Reproduzivel {
    private String genero;
    private String diretor;
    private int anoLancamento;

    public Filme(String id, String titulo, int duracao, double avaliacao,
                 String genero, String diretor, int anoLancamento) {
        super(id, titulo, duracao, avaliacao);
        this.genero = genero;
        this.diretor = diretor;
        this.anoLancamento = anoLancamento;
    }

    public String getGenero() {
        return genero;
    }
    public String getDiretor()  {
        return diretor;
    }
    public int getAnoLancamento(){
        return anoLancamento;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Filme:  ");
        System.out.println("Título: "            + getTitulo());
        System.out.println("Duração: "           + getDuracao() + " min");
        System.out.println("Avaliação: "         + getAvaliacao());
        System.out.println("Gênero: "            + genero);
        System.out.println("Diretor: "           + diretor);
        System.out.println("Ano de lançamento: " + anoLancamento);
    }

    @Override
    public void reproduzir() {
        System.out.println("Reproduzindo o filme: " + getTitulo());
    }

    @Override
    public void pausar() {
        System.out.println("Filme pausado: " + getTitulo());
    }
}