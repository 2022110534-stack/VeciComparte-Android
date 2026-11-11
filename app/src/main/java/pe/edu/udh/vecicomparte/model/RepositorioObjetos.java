
package pe.edu.udh.vecicomparte.model;

import java.util.ArrayList;
import java.util.List;

public class RepositorioObjetos {

    private static final List<Objeto> objetosPublicados =
            new ArrayList<>();

    public static void agregarObjeto(Objeto objeto) {
        objetosPublicados.add(objeto);
    }

    public static List<Objeto> obtenerObjetosPublicados() {
        return new ArrayList<>(objetosPublicados);
    }
}

