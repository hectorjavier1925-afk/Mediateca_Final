package mediateca.modelo;

public class DVD extends MaterialAudiovisual {
    private String director;

    public DVD() {}

    public DVD(String codigo, String titulo, int unidades,
               int duracion, String genero, String director) {
        super(codigo, titulo, unidades, "DVD", duracion, genero);
        this.director = director;
    }

    public String getDirector()          { return director; }
    public void   setDirector(String d)  { this.director = d; }
}