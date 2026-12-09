package com.danielcda.library;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RevistaTest {
    @Test
    void shouldKeepPublisherEditionAndLoanPeriod() {
        Revista revista = new Revista("MAG-1", "Java Magazine", "Oracle", "42");
        assertEquals("Oracle", revista.getEditora());
        assertEquals("42", revista.getEdicao());
        assertEquals(7, revista.getPrazoDias());
    }

    @Test
    void shouldRejectMissingEdition() {
        assertThrows(IllegalArgumentException.class,
                () -> new Revista("MAG-2", "Java Magazine", "Oracle", " "));
    }
}
