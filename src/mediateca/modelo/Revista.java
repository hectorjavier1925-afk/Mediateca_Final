package mediateca.modelo;

public class Revista extends MaterialEscrito {
    private String periodicidad;
    private String fechaPublicacion;

    public Revista() {}

    public Revista(String codigo, String titulo, int unidades, String editorial,
                   String periodicidad, String fechaPublicacion) {
        super(codigo, titulo, unidades, "REVISTA", editorial);
        this.periodicidad     = periodicidad;
        this.fechaPublicacion = fechaPublicacion;
    }

    public String getPeriodicidad()              { return periodicidad; }
    public void   setPeriodicidad(String p)      { this.periodicidad = p; }
    public String getFechaPublicacion()          { return fechaPublicacion; }
    public void   setFechaPublicacion(String f)  { this.fechaPublicacion = f; }
}