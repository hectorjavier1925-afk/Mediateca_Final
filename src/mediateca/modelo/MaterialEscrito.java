package mediateca.modelo;

public class MaterialEscrito extends Material {
    private String editorial;

    public MaterialEscrito() {}

    public MaterialEscrito(String codigo, String titulo, int unidades, String tipo, String editorial) {
        super(codigo, titulo, unidades, tipo);
        this.editorial = editorial;
    }

    public String getEditorial()         { return editorial; }
    public void   setEditorial(String e) { this.editorial = e; }
}
