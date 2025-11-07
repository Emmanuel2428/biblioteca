package modelo;

public class Libro extends MaterialBibliografico {
    private String isbn;

    public Libro(int id, String titulo, String autor, String isbn) {
        super(id, titulo, autor);
        this.isbn = isbn;
    }

    public String getIsbn() { return isbn; }

    @Override
    public String toString() {
        return super.toString() + ", ISBN: " + isbn;
    }
}
