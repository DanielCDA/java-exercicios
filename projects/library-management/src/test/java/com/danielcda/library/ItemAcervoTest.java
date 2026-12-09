package com.danielcda.library;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ItemAcervoTest {
    @Test
    void shouldBecomeUnavailableWhenBorrowed() {
        ItemAcervo livro = new Livro("ISBN-1", "Clean Code", "Robert C. Martin");
        livro.emprestar();
        assertFalse(livro.isDisponivel());
    }

    @Test
    void shouldRejectBorrowingAnUnavailableItem() {
        ItemAcervo livro = new Livro("ISBN-2", "Effective Java", "Joshua Bloch");
        livro.emprestar();
        assertThrows(IllegalStateException.class, livro::emprestar);
    }

    @Test
    void shouldBecomeAvailableAfterReturn() {
        ItemAcervo livro = new Livro("ISBN-3", "Java", "Author");
        livro.emprestar();
        livro.devolver();
        assertTrue(livro.isDisponivel());
    }
}
