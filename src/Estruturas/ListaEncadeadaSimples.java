package Estruturas;

import Modelo.Usuario;

public class ListaEncadeadaSimples {
    private No inicio;
    private int tamanho;

    public ListaEncadeadaSimples() {
        this.inicio = null;
        this.tamanho = 0;
    }

    public void adicionar(Usuario usuario) {
        No novoNo = new No(usuario);
        if (inicio == null) {
            inicio = novoNo;
        } else {
            No atual = inicio;
            while (atual.getProximo() != null) {
                atual = atual.getProximo();
            }
            atual.setProximo(novoNo);
        }
        tamanho++;
    }

    public Usuario buscarPorCredenciais(String username, String senha) {
        No atual = inicio;
        while (atual != null) {
            Usuario user = (Usuario) atual.getConteudo();
            if (user.getNomeUsuario().equals(username) && user.autenticar(username, senha)) {
                return user;
            }
            atual = atual.getProximo();
        }
        return null;
    }

    public int getTamanho() { return tamanho; }
}