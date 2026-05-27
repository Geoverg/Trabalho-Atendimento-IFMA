package Estruturas;

import Modelo.Pessoa;

public class FilaEncadeada {
    private No inicio;
    private No fim;
    private int tamanho;

    public FilaEncadeada() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }

    public void enfileirar(Pessoa pessoa) {
        No novoNo = new No(pessoa);
        if (estaVazia()) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            fim.setProximo(novoNo);
            fim = novoNo;
        }
        tamanho++;
    }

    public Pessoa desenfileirar() {
        if (estaVazia()) return null;

        Pessoa pessoaAtendida = (Pessoa) inicio.getConteudo();
        inicio = inicio.getProximo();

        if (inicio == null) {
            fim = null;
        }
        tamanho--;
        return pessoaAtendida;
    }

    public boolean estaVazia() { return inicio == null; }
    public int getTamanho() { return tamanho; }
    public No getInicio() { return inicio; }
}
