package plataforma;

import catalogo.Catalogo;
import catalogo.Conteudo;
import interfacee.Reproduzivel;
import usuario.Usuario;

import java.util.ArrayList;
import java.util.List;

public class Plataforma {
    private String nome;
    private Catalogo catalogo;
    private List<Usuario> usuarios;

    public Plataforma(String nome) {
        this.nome = nome;
        this.catalogo = new Catalogo();
        this.usuarios = new ArrayList<>();
    }

    public void cadastrarUsuario(Usuario u) {
        usuarios.add(u);
        System.out.println("Usuário " + u.getNome() + " cadastrado na plataforma.");
    }

    public void adicionarConteudo(Conteudo c) {
        catalogo.adicionarConteudo(c);
    }

    public void reproduzir(Usuario u, Conteudo c) {
        System.out.println(u.getNome() + " escolheu assistir:");
        if (c instanceof Reproduzivel) {
            Reproduzivel r = (Reproduzivel) c;
            r.reproduzir();
        } else {
            System.out.println("Este conteúdo não pode ser reproduzido.");
        }
    }

    public void exibirCatalogo() {
        System.out.println("Catálogo da " + nome);
        catalogo.listarTodos();
    }

    public void listarUsuarios() {
        System.out.println("Usuários cadastrados:");
        for (Usuario u : usuarios) {
            System.out.println(u.getNome() + " / " + u.getEmail());
        }
    }

    public void buscarConteudo(String titulo){
        catalogo.buscarPorTitulo(titulo);
    }
}