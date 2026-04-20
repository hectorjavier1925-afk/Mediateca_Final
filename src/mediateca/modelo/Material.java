package mediateca.modelo;

public abstract class Material {
    private String codigo;
    private String titulo;
    private int unidades;
    private String tipo;

    public Material() {}

    public Material(String codigo, String titulo, int unidades, String tipo) {
        this.codigo   = codigo;
        this.titulo   = titulo;
        this.unidades = unidades;
        this.tipo     = tipo;
    }

    public String getCodigo()           { return codigo; }
    public void   setCodigo(String c)   { this.codigo = c; }
    public String getTitulo()           { return titulo; }
    public void   setTitulo(String t)   { this.titulo = t; }
    public int    getUnidades()         { return unidades; }
    public void   setUnidades(int u)    { this.unidades = u; }
    public String getTipo()             { return tipo; }
    public void   setTipo(String t)     { this.tipo = t; }

    @Override
    public String toString() {
        return "[" + tipo + "] " + codigo + " - " + titulo;
    }
}
