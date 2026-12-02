package modelo;

public class Livro extends ItemAcervo {
    private String autor;
    private String isbn;

    public Livro(String codigo, String titulo, String autor, String isbn) {
        super(codigo, titulo);
        this.autor = autor;
        this.isbn = isbn;
    }

    @Override
    public int prazoDias() {
        return 14;
    }

    @Override
    public String toString() {
        return "[Livro] " + super.toString()
                + " | Autor: " + autor + " | ISBN: " + isbn;
    }
}
