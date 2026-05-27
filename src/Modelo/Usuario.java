package Modelo;

public abstract class Usuario {
    private int id;
    private String nomeUsuario;
    private String senha;

    public Usuario(int id, String nomeUsuario, String senha) {
        this.id = id;
        this.nomeUsuario = nomeUsuario;
        this.senha = senha;
    }

    public boolean autenticar(String usuario, String senhaDigitada) {
        return this.nomeUsuario.equals(usuario) && this.senha.equals(senhaDigitada);
    }

    public abstract String getTipo();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNomeUsuario() { return nomeUsuario; }
    public void setNomeUsuario(String nomeUsuario) { this.nomeUsuario = nomeUsuario; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
}