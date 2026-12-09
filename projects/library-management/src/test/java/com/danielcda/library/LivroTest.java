package com.danielcda.library;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LivroTest {
    @Test
    void shouldKeepIsbnAuthorAndLoanPeriod() {
        Livro livro = new Livro("978-0132350884", "Clean Code", "Robert C. Martin");
        assertEquals("978-0132350884", livro.getIsbn());
        assertEquals("Robert C. Martin", livro.getAutor());
        assertEquals(14, livro.getPrazoDias());
    }

    @Test
    void shouldRejectBlankAuthor() {
        assertThrows(IllegalArgumentException.class,
                () -> new Livro("ISBN-1", "Clean Code", " "));
    }
}
