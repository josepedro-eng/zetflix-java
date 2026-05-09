package catalogo;

public abstract class Conteudo {
    private String id;
    private String titulo;
    private int duracao;
    private double avaliacao;

    public Conteudo(String id, String titulo, int duracao, double avaliacao) {
        this.id = id;
        this.titulo = titulo;
        this.duracao = duracao;
        this.avaliacao = avaliacao;
    }

    public String getId() {
        return id;
    }
    public String getTitulo() {
        return titulo;
    }
    public int getDuracao()  {
        return duracao;
    }
    public double getAvaliacao() {
        return avaliacao;
    }

    public abstract void exibirDetalhes();
    }