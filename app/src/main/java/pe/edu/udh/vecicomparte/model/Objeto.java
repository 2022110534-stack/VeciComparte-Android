
package pe.edu.udh.vecicomparte.model;

public class Objeto {

    private final int id;
    private final String nombre;
    private final String categoria;
    private final String ubicacion;
    private final String descripcion;
    private final String estado;
    private final boolean disponible;

    public Objeto(String nombre, String categoria, String ubicacion) {
        this(0, nombre, categoria, ubicacion, "", "", true);
    }

    public Objeto(int id, String nombre, String categoria, String ubicacion) {
        this(id, nombre, categoria, ubicacion, "", "", true);
    }

    public Objeto(String nombre, String categoria, String ubicacion,
                  String descripcion, String estado, boolean disponible) {
        this(0, nombre, categoria, ubicacion, descripcion, estado, disponible);
    }

    public Objeto(int id, String nombre, String categoria, String ubicacion,
                  String descripcion, String estado, boolean disponible) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.descripcion = descripcion;
        this.estado = estado;
        this.disponible = disponible;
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

    public String getDescripcion() {
        return descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public boolean isDisponible() {
        return disponible;
    }
}
