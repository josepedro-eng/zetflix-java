package catalogo;

import interfacee.Reproduzivel;

public class Serie extends Conteudo implements Reproduzivel {
    private int temporadas;
    private int quantidadeEpisodios;
    private boolean emAndamento;
    private String genero;

    public Serie(String id, String titulo, int duracao, double avaliacao, int temporadas, int quantidadeEpisodios, boolean emAndamento, String genero) {
        super(id, titulo, duracao, avaliacao);
        this.temporadas = temporadas;
        this.quantidadeEpisodios = quantidadeEpisodios;
        this.emAndamento = emAndamento;
        this.genero = genero;
    }

    public int getTemporadas() {
        return temporadas;
    }
    public int getQuantidadeEpisodios() {
        return quantidadeEpisodios;
    }
    public boolean isEmAndamento()  {
        return emAndamento;
    }
    public String getGenero() {
        return genero;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println(" Série: ");
        System.out.println("Título: "       + getTitulo());
        System.out.println("Gênero: "       + genero);
        System.out.println("Duração: "      + getDuracao() + " min por episódio");
        System.out.println("Avaliação: "    + getAvaliacao());
        System.out.println("Temporadas: "   + temporadas);
        System.out.println("Episódios: "    + quantidadeEpisodios);
        System.out.println("Em andamento: " + (emAndamento ? "Sim" : "Não"));
    }

    @Override
    public void reproduzir() {
        if (emAndamento) {
            System.out.println("Continuando de onde parou: " + getTitulo());
        } else {
            System.out.println("Iniciando a série: " + getTitulo());
        }
    }

    @Override
    public void pausar() {
        System.out.println("Série pausada: " + getTitulo());
    }
}