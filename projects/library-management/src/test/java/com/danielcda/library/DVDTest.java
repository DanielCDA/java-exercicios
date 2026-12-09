package com.danielcda.library;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DVDTest {
    @Test
    void shouldExposeDurationAndLoanPeriod() {
        DVD dvd = new DVD("DVD-1", "Interstellar", "169 minutes");
        assertEquals("169 minutes", dvd.getDuracao());
        assertEquals(3, dvd.getPrazoDias());
    }

    @Test
    void shouldRejectBlankDuration() {
        assertThrows(IllegalArgumentException.class,
                () -> new DVD("DVD-2", "Film", " "));
    }
}
