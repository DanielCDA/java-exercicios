package com.danielcda.library;

import java.time.LocalDate;
import java.util.Objects;

public class Emprestimo {
    private static int contadorId = 1;

    private final int id;
    private final Usuario usuario;
    private final ItemAcervo item;
    private final LocalDate dataEmprestimo;
    private final LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao;

    public Emprestimo(Usuario usuario, ItemAcervo item) {
        this(usuario, item, LocalDate.now());
    }

    public Emprestimo(Usuario usuario, ItemAcervo item, LocalDate dataEmprestimo) {
        this.usuario = Objects.requireNonNull(usuario, "User is required.");
        this.item = Objects.requireNonNull(item, "Item is required.");
        this.dataEmprestimo = Objects.requireNonNull(dataEmprestimo, "Loan date is required.");
        if (item.getPrazoDias() <= 0) {
            throw new IllegalArgumentException("The loan period must be greater than zero.");
        }

        item.emprestar();
        this.id = contadorId++;
        this.dataPrevistaDevolucao = dataEmprestimo.plusDays(item.getPrazoDias());
    }

    public int getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public ItemAcervo getItem() {
        return item;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataPrevistaDevolucao() {
        return dataPrevistaDevolucao;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public boolean isDevolvido() {
        return dataDevolucao != null;
    }

    public boolean isAtrasado(LocalDate dataAtual) {
        Objects.requireNonNull(dataAtual, "Current date is required.");
        return !isDevolvido() && dataAtual.isAfter(dataPrevistaDevolucao);
    }

    public boolean isAtrasado(String dataAtual) {
        return isAtrasado(LocalDate.parse(dataAtual));
    }

    public void devolver() {
        devolver(LocalDate.now());
    }

    public void devolver(LocalDate dataDevolucao) {
        Objects.requireNonNull(dataDevolucao, "Return date is required.");
        if (isDevolvido()) {
            throw new IllegalStateException("This loan has already been returned.");
        }
        if (dataDevolucao.isBefore(dataEmprestimo)) {
            throw new IllegalArgumentException("Return date cannot precede the loan date.");
        }
        item.devolver();
        this.dataDevolucao = dataDevolucao;
    }

    @Override
    public String toString() {
        return "Loan{ID=" + id + ", user=" + usuario.getNome()
                + ", item=" + item.getTitulo() + ", loanDate=" + dataEmprestimo
                + ", dueDate=" + dataPrevistaDevolucao
                + ", returnDate=" + dataDevolucao + "}";
    }
}
