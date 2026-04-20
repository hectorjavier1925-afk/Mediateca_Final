package mediateca.modelo;

public class CDAudio extends MaterialAudiovisual {
    private String artista;
    private int    numCanciones;

    public CDAudio() {}

    public CDAudio(String codigo, String titulo, int unidades,
                   int duracion, String genero,
                   String artista, int numCanciones) {
        super(codigo, titulo, unidades, "CDAUDIO", duracion, genero);
        this.artista      = artista;
        this.numCanciones = numCanciones;
    }

    public String getArtista()           { return artista; }
    public void   setArtista(String a)   { this.artista = a; }
    public int    getNumCanciones()      { return numCanciones; }
    public void   setNumCanciones(int n) { this.numCanciones = n; }
}