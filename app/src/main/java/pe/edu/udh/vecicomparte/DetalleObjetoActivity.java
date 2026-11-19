
package pe.edu.udh.vecicomparte;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import pe.edu.udh.vecicomparte.model.DatabaseHelper;



import androidx.appcompat.app.AppCompatActivity;

public class DetalleObjetoActivity extends AppCompatActivity {

    private TextView tvNombreDetalle;
    private TextView tvCategoriaDetalle;
    private TextView tvUbicacionDetalle;
    private Button btnSolicitarPrestamo;
    private Button btnEditarObjeto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_objeto);

        tvNombreDetalle = findViewById(R.id.tvNombreDetalle);
        tvCategoriaDetalle = findViewById(R.id.tvCategoriaDetalle);
        tvUbicacionDetalle = findViewById(R.id.tvUbicacionDetalle);
        btnSolicitarPrestamo = findViewById(R.id.btnSolicitarPrestamo);
        btnEditarObjeto = findViewById(R.id.btnEditarObjeto);
        Button btnEliminarObjeto = findViewById(R.id.btnEliminarObjeto);


        String nombre = getIntent().getStringExtra("nombre");
        String categoria = getIntent().getStringExtra("categoria");
        String ubicacion = getIntent().getStringExtra("ubicacion");
        int idObjeto = getIntent().getIntExtra("idObjeto", 0);

        tvNombreDetalle.setText(
                nombre != null ? nombre : "Sin nombre"
        );

        tvCategoriaDetalle.setText(
                "Categoría: " +
                        (categoria != null ? categoria : "No especificada")
        );

        tvUbicacionDetalle.setText(
                "Ubicación: " +
                        (ubicacion != null ? ubicacion : "No especificada")
        );

        btnSolicitarPrestamo.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DetalleObjetoActivity.this,
                    SolicitudPrestamoActivity.class
            );

            intent.putExtra(
                    "nombre",
                    tvNombreDetalle.getText().toString()
            );

            startActivity(intent);
        });

        btnEditarObjeto.setOnClickListener(v -> {

            if (idObjeto <= 0) {
                Toast.makeText(
                        this,
                        "Este objeto todavía no tiene un ID válido",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            Intent intent = new Intent(
                    DetalleObjetoActivity.this,
                    PublicarObjetoActivity.class
            );

            intent.putExtra("idObjeto", idObjeto);
            intent.putExtra("nombreObjeto", nombre);
            intent.putExtra("categoriaObjeto", categoria);
            intent.putExtra("ubicacionObjeto", ubicacion);


            intent.putExtra(
                    "descripcionObjeto",
                    getIntent().getStringExtra("descripcion")
            );

            intent.putExtra(
                    "estadoObjeto",
                    getIntent().getStringExtra("estado")
            );

            intent.putExtra(
                    "disponibleObjeto",
                    getIntent().getBooleanExtra("disponible", true)
            );



            startActivity(intent);
            finish();

        });

        btnEliminarObjeto.setOnClickListener(v -> {

            if (idObjeto <= 0) {
                Toast.makeText(
                        this,
                        "Este objeto no se puede eliminar",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            new AlertDialog.Builder(this)
                    .setTitle("Eliminar objeto")
                    .setMessage("¿Estás seguro de que deseas eliminar este objeto?")
                    .setPositiveButton("Eliminar", (dialog, which) -> {

                        try (DatabaseHelper databaseHelper = new DatabaseHelper(this)) {

                            int resultado = databaseHelper.eliminarObjeto(idObjeto);

                            if (resultado > 0) {
                                Toast.makeText(
                                        this,
                                        "Objeto eliminado correctamente",
                                        Toast.LENGTH_SHORT
                                ).show();

                                finish();
                            } else {
                                Toast.makeText(
                                        this,
                                        "No se pudo eliminar el objeto",
                                        Toast.LENGTH_SHORT
                                ).show();
                            }
                        }
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
        });

    }

}
