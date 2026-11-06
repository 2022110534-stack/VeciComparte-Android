
package pe.edu.udh.vecicomparte.controller;

import java.util.ArrayList;
import java.util.List;

import pe.edu.udh.vecicomparte.model.Objeto;

public class ObjetoController {

    public List<Objeto> obtenerObjetos() {

        List<Objeto> objetos = new ArrayList<>();

        objetos.add(new Objeto(
                "Taladro eléctrico",
                "Herramientas",
                "Amarilis"
        ));

        objetos.add(new Objeto(
                "Bicicleta",
                "Deportes",
                "Huánuco"
        ));

        objetos.add(new Objeto(
                "Escalera",
                "Herramientas",
                "Pillco Marca"
        ));

        objetos.add(new Objeto(
                "Libro de programación",
                "Libros",
                "Amarilis"
        ));

        objetos.add(new Objeto(
                "Proyector multimedia",
                "Tecnología",
                "Huánuco"
        ));

        return objetos;
    }
}
