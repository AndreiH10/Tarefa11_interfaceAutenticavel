package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        UsuarioSistema user = new UsuarioSistema("joao_silva", "12345");
        Administrador admin = new Administrador("admin_pedro", "root@2024");

        // Testando o Usuário
        System.out.println("--- Teste Usuário ---");
        boolean logouUser = user.login("joao_silva", "12345");
        System.out.println("Login realizado? " + logouUser);

        // Testando o Administrador
        System.out.println("\n--- Teste Admin ---");
        boolean logouAdmin = admin.login("admin_pedro", "senha_errada");
        System.out.println("Login realizado? " + logouAdmin);
    }
}
