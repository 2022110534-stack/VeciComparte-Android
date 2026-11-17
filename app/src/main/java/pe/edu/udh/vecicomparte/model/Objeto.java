
package pe.edu.udh.vecicomparte.model;

public class Objeto {

    private final int id;
    private final String nombre;
    private final String categoria;
    private final String ubicacion;

    public Objeto(String nombre, String categoria, String ubicacion) {
        this.id = 0;
        this.nombre = nombre;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
    }

    public Objeto(int id, String nombre, String categoria, String ubicacion) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
    }

    public int getId() {
        return id;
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
