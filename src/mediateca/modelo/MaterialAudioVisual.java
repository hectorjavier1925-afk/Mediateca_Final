package mediateca.modelo;

public class MaterialAudiovisual extends Material {
    private int    duracion;
    private String genero;

    public MaterialAudiovisual() {}

    public MaterialAudiovisual(String codigo, String titulo, int unidades,
                                String tipo, int duracion, String genero) {
        super(codigo, titulo, unidades, tipo);
        this.duracion = duracion;
        this.genero   = genero;
    }

    public int    getDuracion()          { return duracion; }
    public void   setDuracion(int d)     { this.duracion = d; }
    public String getGenero()            { return genero; }
    public void   setGenero(String g)    { this.genero = g; }
}