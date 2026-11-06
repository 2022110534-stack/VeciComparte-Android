
package pe.edu.udh.vecicomparte;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetalleObjetoActivity extends AppCompatActivity {

    private TextView tvNombreDetalle;
    private TextView tvCategoriaDetalle;
    private TextView tvUbicacionDetalle;
    private Button btnSolicitarPrestamo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_objeto);

        tvNombreDetalle = findViewById(R.id.tvNombreDetalle);
        tvCategoriaDetalle = findViewById(R.id.tvCategoriaDetalle);
        tvUbicacionDetalle = findViewById(R.id.tvUbicacionDetalle);
        btnSolicitarPrestamo = findViewById(R.id.btnSolicitarPrestamo);

        String nombre = getIntent().getStringExtra("nombre");
        String categoria = getIntent().getStringExtra("categoria");
        String ubicacion = getIntent().getStringExtra("ubicacion");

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

            android.content.Intent intent =
                    new android.content.Intent(
                            DetalleObjetoActivity.this,
                            SolicitudPrestamoActivity.class
                    );

            intent.putExtra(
                    "nombre",
                    tvNombreDetalle.getText().toString()
            );

            startActivity(intent);
        });

    }
}
