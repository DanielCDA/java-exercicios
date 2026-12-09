package com.danielcda.library;

import java.util.regex.Pattern;

public class Usuario {
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    private static int contadorId = 1;

    private final int id;
    private String nome;
    private String email;

    public Usuario(String nome, String email) {
        this.nome = validarNome(nome);
        this.email = validarEmail(email);
        this.id = contadorId++;
    }

    private static String validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        return nome.trim();
    }

    private static String validarEmail(String email) {
        if (email == null || !EMAIL_PATTERN.matcher(email.trim()).matches()) {
            throw new IllegalArgumentException("A valid email address is required.");
        }
        return email.trim();
    }

    public void setNome(String nome) {
        this.nome = validarNome(nome);
    }

    public void setEmail(String email) {
        this.email = validarEmail(email);
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "User{ID=" + id + ", name='" + nome + "', email='" + email + "'}";
    }
}
