package usuario;

import catalogo.Conteudo;
import interfacee.Avaliar;

public class Usuario implements Avaliar {
    private String id;
    private String nome;
    private String email;
    private PlanoAssinatura plano;


    public Usuario(String id, String nome, String email, PlanoAssinatura plano){
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.plano = plano;
    }

    public String getId(){
        return id;
    }

    public String getNome(){
        return nome;
    }

    public String getEmail(){
        return email;
    }


    public void assistir(Conteudo conteudo){
        System.out.println("Conteúdo assistido: " + conteudo.getTitulo() + " pelo usuário: " + nome);
    }

    @Override
    public void avaliar(Conteudo conteudo,int nota){
        System.out.println("Conteudo assistido" + conteudo.getTitulo()+ " pelo usuario" + nome +" teve uma nota de "  + nota + " pontos.");
    }
}
