
package pe.edu.udh.vecicomparte.controller;

import android.content.Context;

import java.util.List;

import pe.edu.udh.vecicomparte.model.DatabaseHelper;
import pe.edu.udh.vecicomparte.model.Objeto;

public class ObjetoController {

    private final DatabaseHelper databaseHelper;

    public ObjetoController(Context context) {
        databaseHelper = new DatabaseHelper(context);
    }

    public List<Objeto> obtenerObjetos() {
        return databaseHelper.obtenerObjetos();
    }
}
