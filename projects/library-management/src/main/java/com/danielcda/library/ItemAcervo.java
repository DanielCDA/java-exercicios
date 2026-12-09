package com.danielcda.library;

public abstract class ItemAcervo {
    private final String codigo;
    private final String titulo;
    private boolean disponivel = true;

    protected ItemAcervo(String codigo, String titulo) {
        this.codigo = validarTexto(codigo, "Code");
        this.titulo = validarTexto(titulo, "Title");
    }

    public final void emprestar() {
        if (!disponivel) {
            throw new IllegalStateException("This item is already on loan.");
        }
        disponivel = false;
    }

    public final void devolver() {
        if (disponivel) {
            throw new IllegalStateException("This item is already available.");
        }
        disponivel = true;
    }

    protected static String validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " cannot be empty.");
        }
        return valor.trim();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public abstract int getPrazoDias();

    @Override
    public String toString() {
        return "Code: " + codigo + ", Title: " + titulo
                + ", Available: " + disponivel;
    }
}
