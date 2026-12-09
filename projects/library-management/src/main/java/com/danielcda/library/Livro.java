package com.danielcda.library;

public class Livro extends ItemAcervo {
    private final String isbn;
    private String autor;

    public Livro(String isbn, String titulo, String autor) {
        super(isbn, titulo);
        this.isbn = validarTexto(isbn, "ISBN");
        this.autor = validarTexto(autor, "Author");
    }

    public void setAutor(String autor) {
        this.autor = validarTexto(autor, "Author");
    }

    public String getIsbn() {
        return isbn;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public int getPrazoDias() {
        return 14;
    }

    @Override
    public String toString() {
        return "Book{ISBN='" + isbn + "', title='" + getTitulo()
                + "', author='" + autor + "', available=" + isDisponivel() + "}";
    }
}
