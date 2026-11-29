
package pe.edu.udh.vecicomparte.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "vecicomparte.db";
    private static final int DATABASE_VERSION = 5;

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
                        "ubicacion TEXT NOT NULL, " +
                        "descripcion TEXT NOT NULL DEFAULT '', " +
                        "estado TEXT NOT NULL DEFAULT '', " +
                        "disponible INTEGER NOT NULL DEFAULT 1)"
        );

        crearTablaSolicitudes(db);
        crearTablaUsuarios(db);
    }

    private void crearTablaSolicitudes(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE IF NOT EXISTS solicitudes (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "objeto TEXT NOT NULL, " +
                        "fecha_inicio TEXT NOT NULL, " +
                        "fecha_fin TEXT NOT NULL, " +
                        "motivo TEXT NOT NULL, " +
                        "estado TEXT NOT NULL DEFAULT 'Pendiente')"
        );
    }

    private void crearTablaUsuarios(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE IF NOT EXISTS usuarios (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "nombre TEXT NOT NULL, " +
                        "correo TEXT NOT NULL UNIQUE, " +
                        "contrasena_hash TEXT NOT NULL, " +
                        "barrio TEXT NOT NULL, " +
                        "telefono TEXT NOT NULL DEFAULT '')"
        );
    }

    @Override
    public void onUpgrade(
            SQLiteDatabase db,
            int oldVersion,
            int newVersion) {

        if (oldVersion < 2) {
            crearTablaSolicitudes(db);
        }

        if (oldVersion < 3) {
            db.execSQL(
                    "ALTER TABLE objetos ADD COLUMN descripcion TEXT NOT NULL DEFAULT ''"
            );

            db.execSQL(
                    "ALTER TABLE objetos ADD COLUMN estado TEXT NOT NULL DEFAULT ''"
            );

            db.execSQL(
                    "ALTER TABLE objetos ADD COLUMN disponible INTEGER NOT NULL DEFAULT 1"
            );
        }

        if (oldVersion < 4) {
            db.execSQL(
                    "CREATE TABLE IF NOT EXISTS usuarios (" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                            "nombre TEXT NOT NULL, " +
                            "correo TEXT NOT NULL UNIQUE, " +
                            "contrasena_hash TEXT NOT NULL, " +
                            "barrio TEXT NOT NULL)"
            );
        }

        if (oldVersion < 5) {
            db.execSQL(
                    "ALTER TABLE usuarios ADD COLUMN telefono TEXT NOT NULL DEFAULT ''"
            );
        }
    }

    public long guardarObjeto(Objeto objeto) {
        SQLiteDatabase db = getWritableDatabase();

        ContentValues valores = new ContentValues();
        valores.put("nombre", objeto.getNombre());
        valores.put("categoria", objeto.getCategoria());
        valores.put("ubicacion", objeto.getUbicacion());
        valores.put("descripcion", objeto.getDescripcion());
        valores.put("estado", objeto.getEstado());
        valores.put("disponible", objeto.isDisponible() ? 1 : 0);

        return db.insert("objetos", null, valores);
    }

    public List<Objeto> obtenerObjetos() {
        List<Objeto> lista = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        try (Cursor cursor = db.rawQuery(
                "SELECT id, nombre, categoria, ubicacion, descripcion, estado, disponible " +
                        "FROM objetos ORDER BY id DESC",
                null
        )) {
            while (cursor.moveToNext()) {
                Objeto objeto = new Objeto(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getInt(6) == 1
                );

                lista.add(objeto);
            }
        }

        return lista;
    }

    public long guardarSolicitud(
            String objeto,
            String fechaInicio,
            String fechaFin,
            String motivo) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues valores = new ContentValues();
        valores.put("objeto", objeto);
        valores.put("fecha_inicio", fechaInicio);
        valores.put("fecha_fin", fechaFin);
        valores.put("motivo", motivo);
        valores.put("estado", "Pendiente");

        return db.insert("solicitudes", null, valores);
    }

    public List<String[]> obtenerSolicitudes() {
        List<String[]> lista = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        try (Cursor cursor = db.rawQuery(
                "SELECT id, objeto, fecha_inicio, fecha_fin, motivo, estado " +
                        "FROM solicitudes ORDER BY id DESC",
                null
        )) {
            while (cursor.moveToNext()) {
                lista.add(new String[]{
                        String.valueOf(cursor.getInt(0)),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5)
                });
            }
        }

        return lista;
    }

    public int actualizarObjeto(
            int id,
            String nombre,
            String categoria,
            String ubicacion) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues valores = new ContentValues();
        valores.put("nombre", nombre);
        valores.put("categoria", categoria);
        valores.put("ubicacion", ubicacion);

        return db.update(
                "objetos",
                valores,
                "id = ?",
                new String[]{String.valueOf(id)}
        );
    }

    public int actualizarObjeto(
            int id,
            String nombre,
            String categoria,
            String ubicacion,
            String descripcion,
            String estado,
            boolean disponible) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues valores = new ContentValues();
        valores.put("nombre", nombre);
        valores.put("categoria", categoria);
        valores.put("ubicacion", ubicacion);
        valores.put("descripcion", descripcion);
        valores.put("estado", estado);
        valores.put("disponible", disponible ? 1 : 0);

        return db.update(
                "objetos",
                valores,
                "id = ?",
                new String[]{String.valueOf(id)}
        );
    }

    public int eliminarObjeto(int id) {
        SQLiteDatabase db = getWritableDatabase();

        return db.delete(
                "objetos",
                "id = ?",
                new String[]{String.valueOf(id)}
        );
    }

    public int actualizarEstadoSolicitud(
            int id,
            String nuevoEstado) {

        if (!nuevoEstado.equals("Aprobada") &&
                !nuevoEstado.equals("Rechazada")) {
            return 0;
        }

        SQLiteDatabase db = getWritableDatabase();

        ContentValues valores = new ContentValues();
        valores.put("estado", nuevoEstado);

        return db.update(
                "solicitudes",
                valores,
                "id = ? AND estado = ?",
                new String[]{
                        String.valueOf(id),
                        "Pendiente"
                }
        );
    }

    public long guardarUsuario(
            String nombre,
            String correo,
            String contrasenaHash,
            String barrio) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues valores = new ContentValues();
        valores.put("nombre", nombre);
        valores.put(
                "correo",
                correo.trim().toLowerCase(Locale.ROOT)
        );
        valores.put("contrasena_hash", contrasenaHash);
        valores.put("barrio", barrio);
        valores.put("telefono", "");

        return db.insertWithOnConflict(
                "usuarios",
                null,
                valores,
                SQLiteDatabase.CONFLICT_IGNORE
        );
    }

    public boolean existeCorreo(String correo) {
        SQLiteDatabase db = getReadableDatabase();

        try (Cursor cursor = db.rawQuery(
                "SELECT id FROM usuarios WHERE correo = ? LIMIT 1",
                new String[]{
                        correo.trim().toLowerCase(Locale.ROOT)
                }
        )) {
            return cursor.moveToFirst();
        }
    }

    public List<String[]> obtenerUsuarios() {
        List<String[]> lista = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        try (Cursor cursor = db.rawQuery(
                "SELECT id, nombre, correo, barrio, telefono " +
                        "FROM usuarios ORDER BY id DESC",
                null
        )) {
            while (cursor.moveToNext()) {
                lista.add(new String[]{
                        String.valueOf(cursor.getInt(0)),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4)
                });
            }
        }

        return lista;
    }

    public String[] obtenerUsuarioPorId(int id) {
        SQLiteDatabase db = getReadableDatabase();

        try (Cursor cursor = db.rawQuery(
                "SELECT id, nombre, correo, barrio, telefono " +
                        "FROM usuarios WHERE id = ?",
                new String[]{String.valueOf(id)}
        )) {
            if (cursor.moveToFirst()) {
                return new String[]{
                        String.valueOf(cursor.getInt(0)),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4)
                };
            }
        }

        return null;
    }

    public int actualizarPerfil(
            int id,
            String nombre,
            String correo,
            String telefono,
            String barrio) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues valores = new ContentValues();
        valores.put("nombre", nombre.trim());
        valores.put(
                "correo",
                correo.trim().toLowerCase(Locale.ROOT)
        );
        valores.put("telefono", telefono.trim());
        valores.put("barrio", barrio.trim());

        return db.updateWithOnConflict(
                "usuarios",
                valores,
                "id = ?",
                new String[]{String.valueOf(id)},
                SQLiteDatabase.CONFLICT_IGNORE
        );
    }

    public String[] obtenerCredencialesPorCorreo(String correo) {
        SQLiteDatabase db = getReadableDatabase();

        try (Cursor cursor = db.rawQuery(
                "SELECT id, contrasena_hash FROM usuarios WHERE correo = ? LIMIT 1",
                new String[]{
                        correo.trim().toLowerCase(java.util.Locale.ROOT)
                }
        )) {
            if (cursor.moveToFirst()) {
                return new String[]{
                        String.valueOf(cursor.getInt(0)),
                        cursor.getString(1)
                };
            }
        }

        return null;
    }

}
