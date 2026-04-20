package mediateca.modelo;

public class Libro extends MaterialEscrito {
    private String ISBN;
    private String autor;
    private int    numPaginas;
    private int    anioPublicacion;

    public Libro() {}

    public Libro(String codigo, String titulo, int unidades, String editorial,
                 String ISBN, String autor, int numPaginas, int anioPublicacion) {
        super(codigo, titulo, unidades, "LIBRO", editorial);
        this.ISBN            = ISBN;
        this.autor           = autor;
        this.numPaginas      = numPaginas;
        this.anioPublicacion = anioPublicacion;
    }

    public String getISBN()                 { return ISBN; }
    public void   setISBN(String i)         { this.ISBN = i; }
    public String getAutor()                { return autor; }
    public void   setAutor(String a)        { this.autor = a; }
    public int    getNumPaginas()           { return numPaginas; }
    public void   setNumPaginas(int n)      { this.numPaginas = n; }
    public int    getAnioPublicacion()      { return anioPublicacion; }
    public void   setAnioPublicacion(int a) { this.anioPublicacion = a; }
}