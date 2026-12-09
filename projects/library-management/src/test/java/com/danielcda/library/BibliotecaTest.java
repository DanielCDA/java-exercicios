package com.danielcda.library;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BibliotecaTest {
    @Test
    void shouldRegisterLoanAndMakeItemUnavailable() {
        Biblioteca biblioteca = new Biblioteca();
        Usuario usuario = new Usuario("Ana", "ana@example.com");
        Livro livro = new Livro("ISBN-1", "Clean Code", "Robert C. Martin");
        biblioteca.adicionarUsuario(usuario);
        biblioteca.adicionarItem(livro);

        Emprestimo emprestimo = biblioteca.realizarEmprestimo(usuario.getId(), livro.getCodigo());

        assertEquals(1, biblioteca.getEmprestimos().size());
        assertFalse(livro.isDisponivel());
        assertEquals(emprestimo, biblioteca.getEmprestimos().get(0));
    }

    @Test
    void shouldNotRegisterFailedLoan() {
        Biblioteca biblioteca = new Biblioteca();
        Usuario usuario = new Usuario("Ana", "ana@example.com");
        Livro livro = new Livro("ISBN-2", "Clean Code", "Robert C. Martin");
        biblioteca.adicionarUsuario(usuario);
        biblioteca.adicionarItem(livro);
        biblioteca.realizarEmprestimo(usuario.getId(), livro.getCodigo());

        assertThrows(IllegalStateException.class,
                () -> biblioteca.realizarEmprestimo(usuario.getId(), livro.getCodigo()));
        assertEquals(1, biblioteca.getEmprestimos().size());
    }

    @Test
    void shouldReturnItemAndRejectUnknownUserOrItem() {
        Biblioteca biblioteca = new Biblioteca();
        Usuario usuario = new Usuario("Ana", "ana@example.com");
        Livro livro = new Livro("ISBN-3", "Clean Code", "Robert C. Martin");
        biblioteca.adicionarUsuario(usuario);
        biblioteca.adicionarItem(livro);

        assertThrows(IllegalArgumentException.class,
                () -> biblioteca.realizarEmprestimo(-1, livro.getCodigo()));
        assertThrows(IllegalArgumentException.class,
                () -> biblioteca.realizarEmprestimo(usuario.getId(), "missing"));

        Emprestimo emprestimo = biblioteca.realizarEmprestimo(usuario.getId(), livro.getCodigo());
        biblioteca.realizarDevolucao(emprestimo.getId());
        assertTrue(livro.isDisponivel());
    }

    @Test
    void shouldRejectDuplicateItemCodes() {
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.adicionarItem(new Livro("ISBN-4", "First", "Author"));

        assertThrows(IllegalArgumentException.class,
                () -> biblioteca.adicionarItem(new DVD("ISBN-4", "Second", "90 minutes")));
    }

    @Test
    void shouldEnforceMaximumCollectionSize() {
        Biblioteca biblioteca = new Biblioteca();
        for (int i = 0; i < 100; i++) {
            biblioteca.adicionarItem(new DVD("DVD-" + i, "Film " + i, "90 minutes"));
        }

        assertThrows(IllegalStateException.class,
                () -> biblioteca.adicionarItem(new DVD("DVD-100", "Extra film", "90 minutes")));
    }
}
