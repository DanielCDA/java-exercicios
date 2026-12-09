package com.danielcda.library;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {
    @Test
    void shouldCreateUserWithValidDetails() {
        Usuario usuario = new Usuario("Ana", "ana@example.com");
        assertEquals("Ana", usuario.getNome());
        assertEquals("ana@example.com", usuario.getEmail());
        assertTrue(usuario.getId() > 0);
    }

    @Test
    void shouldRejectInvalidEmail() {
        assertThrows(IllegalArgumentException.class,
                () -> new Usuario("Ana", "invalid-email"));
    }
}
