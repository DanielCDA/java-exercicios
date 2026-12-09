package com.danielcda.library;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Biblioteca {
    private static final int CAPACIDADE_MAXIMA = 100;

    private final List<ItemAcervo> acervo = new ArrayList<>();
    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();

    public void adicionarItem(ItemAcervo item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }
        if (acervo.size() >= CAPACIDADE_MAXIMA) {
            throw new IllegalStateException("The collection has reached its capacity.");
        }
        boolean codigoExiste = acervo.stream()
                .anyMatch(existente -> existente.getCodigo().equals(item.getCodigo()));
        if (codigoExiste) {
            throw new IllegalArgumentException("An item with this code already exists.");
        }
        acervo.add(item);
    }

    public void adicionarUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("User cannot be null.");
        }
        if (usuarios.size() >= CAPACIDADE_MAXIMA) {
            throw new IllegalStateException("The user registry has reached its capacity.");
        }
        usuarios.add(usuario);
    }

    public Emprestimo realizarEmprestimo(int usuarioId, String codigoItem) {
        Usuario usuario = usuarios.stream()
                .filter(u -> u.getId() == usuarioId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("User not found."));

        ItemAcervo item = acervo.stream()
                .filter(i -> i.getCodigo().equals(codigoItem))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Item not found."));

        Emprestimo emprestimo = new Emprestimo(usuario, item);
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    public Emprestimo realizarDevolucao(int emprestimoId) {
        Emprestimo emprestimo = emprestimos.stream()
                .filter(e -> e.getId() == emprestimoId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Loan not found."));
        emprestimo.devolver();
        return emprestimo;
    }

    public List<ItemAcervo> getItensDisponiveis() {
        return acervo.stream().filter(ItemAcervo::isDisponivel).toList();
    }

    public List<ItemAcervo> getAcervo() {
        return Collections.unmodifiableList(acervo);
    }

    public List<Usuario> getUsuarios() {
        return Collections.unmodifiableList(usuarios);
    }

    public List<Emprestimo> getEmprestimos() {
        return Collections.unmodifiableList(emprestimos);
    }

    public void listarDisponiveis() {
        System.out.println("=== Available items ===");
        getItensDisponiveis().forEach(System.out::println);
    }
}
