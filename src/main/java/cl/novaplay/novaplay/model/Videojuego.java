package cl.novaplay.novaplay.model;

public class Videojuego  extends Producto{
    private String plataforma;
    private String edicion;

    public Videojuego(String codigo, String nombre, String marca, Integer precioBase, String plataforma, String edicion) {
        super(codigo, nombre, marca, precioBase);
        this.plataforma = plataforma;
        this.edicion = edicion;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String getEdicion() {
        return edicion;
    }

    public void setEdicion(String edicion) {
        this.edicion = edicion;
    }

    @Override
    public Integer calcularPrecioFinal() {
        int recargo = 0;
        if ("Deluxe".equals(edicion)){
            recargo = 10000;
        } else if ("Coleccionista".equals(edicion)){
            recargo = 30000;
        }
        return getPrecioBase() + recargo;
    }
}
