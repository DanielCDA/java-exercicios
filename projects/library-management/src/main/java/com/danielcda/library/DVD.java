package com.danielcda.library;

public class DVD extends ItemAcervo {
    private final String duracao;

    public DVD(String codigo, String titulo, String duracao) {
        super(codigo, titulo);
        this.duracao = validarTexto(duracao, "Duration");
    }

    public String getDuracao() {
        return duracao;
    }

    @Override
    public int getPrazoDias() {
        return 3;
    }

    @Override
    public String toString() {
        return "DVD{code='" + getCodigo() + "', title='" + getTitulo()
                + "', duration='" + duracao + "', available=" + isDisponivel() + "}";
    }
}
