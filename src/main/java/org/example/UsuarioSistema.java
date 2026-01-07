package org.example;

public class UsuarioSistema implements Autenticavel{
    private String usuario;
    private String senha;

    public UsuarioSistema(String usuario, String senha){
        this.usuario = usuario;
        this.senha = senha;
    }

    @Override
    public boolean login(String usuario, String senha) {
        return this.usuario.equals(usuario) && senha.equals(senha);
    }
}
