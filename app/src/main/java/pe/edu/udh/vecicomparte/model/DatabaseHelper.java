
package pe.edu.udh.vecicomparte.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "vecicomparte.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE objetos (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "nombre TEXT NOT NULL, " +
                        "categoria TEXT NOT NULL, " +
                        "ubicacion TEXT NOT NULL)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS objetos");
        onCreate(db);
    }

    public long guardarObjeto(Objeto objeto) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues valores = new ContentValues();
        valores.put("nombre", objeto.getNombre());
        valores.put("categoria", objeto.getCategoria());
        valores.put("ubicacion", objeto.getUbicacion());

        return db.insert("objetos", null, valores);
    }

    public List<Objeto> obtenerObjetos() {

        List<Objeto> lista = new ArrayList<>();

        SQLiteDatabase db = getReadableDatabase();

        try (Cursor cursor = db.rawQuery(
                "SELECT nombre, categoria, ubicacion FROM objetos",
                null
        )) {

            while (cursor.moveToNext()) {

                lista.add(new Objeto(
                        cursor.getString(0),
                        cursor.getString(1),
                        cursor.getString(2)
                ));
            }
        }

        return lista;
    }
}

