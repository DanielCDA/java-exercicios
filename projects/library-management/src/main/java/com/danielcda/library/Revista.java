package com.danielcda.library;

public class Revista extends ItemAcervo {
    private final String editora;
    private final String edicao;

    public Revista(String codigo, String titulo, String editora, String edicao) {
        super(codigo, titulo);
        this.editora = validarTexto(editora, "Publisher");
        this.edicao = validarTexto(edicao, "Edition");
    }

    public String getEditora() {
        return editora;
    }

    public String getEdicao() {
        return edicao;
    }

    @Override
    public int getPrazoDias() {
        return 7;
    }

    @Override
    public String toString() {
        return "Magazine{code='" + getCodigo() + "', title='" + getTitulo()
                + "', publisher='" + editora + "', edition='" + edicao
                + "', available=" + isDisponivel() + "}";
    }
}
