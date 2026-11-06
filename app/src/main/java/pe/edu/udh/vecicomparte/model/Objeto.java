
package pe.edu.udh.vecicomparte.model;

public class Objeto {

    private final String nombre;
    private final String categoria;
    private final String ubicacion;

    public Objeto(String nombre, String categoria, String ubicacion) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getUbicacion() {
        return ubicacion;
    }
}
