package Modelo;

public class Administrador extends Usuario {

    public Administrador(int id, String nomeUsuario, String senha) {
        super(id, nomeUsuario, senha);
    }

    @Override
    public String getTipo() {
        return "ADMINISTRADOR";
    }
}