package Estruturas;

public class No {
    private Object conteudo;
    private No proximo;

    public No(Object conteudo) {
        this.conteudo = conteudo;
        this.proximo = null;
    }

    public Object getConteudo() { return conteudo; }
    public void setConteudo(Object conteudo) { this.conteudo = conteudo; }

    public No getProximo() { return proximo; }
    public void setProximo(No proximo) { this.proximo = proximo; }
}