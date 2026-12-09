package com.danielcda.library;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class EmprestimoTest {
    @Test
    void shouldCalculateDueDateUsingItemLoanPeriod() {
        LocalDate inicio = LocalDate.of(2026, 1, 10);
        Emprestimo emprestimo = new Emprestimo(
                new Usuario("Ana", "ana@example.com"),
                new Livro("ISBN-1", "Clean Code", "Robert C. Martin"),
                inicio);

        assertEquals(inicio.plusDays(14), emprestimo.getDataPrevistaDevolucao());
    }

    @Test
    void shouldBeOverdueOnlyAfterDueDateWhileNotReturned() {
        LocalDate inicio = LocalDate.of(2026, 1, 10);
        Emprestimo emprestimo = new Emprestimo(
                new Usuario("Joao", "joao@example.com"),
                new DVD("DVD-1", "Film", "100 minutes"),
                inicio);

        assertFalse(emprestimo.isAtrasado(inicio.plusDays(3)));
        assertTrue(emprestimo.isAtrasado(inicio.plusDays(4)));
        emprestimo.devolver(inicio.plusDays(4));
        assertFalse(emprestimo.isAtrasado(inicio.plusDays(5)));
    }

    @Test
    void shouldRejectSecondReturn() {
        Emprestimo emprestimo = new Emprestimo(
                new Usuario("Ana", "ana@example.com"),
                new Livro("ISBN-2", "Book", "Author"),
                LocalDate.of(2026, 2, 1));
        emprestimo.devolver(LocalDate.of(2026, 2, 2));

        assertThrows(IllegalStateException.class,
                () -> emprestimo.devolver(LocalDate.of(2026, 2, 3)));
    }
}
