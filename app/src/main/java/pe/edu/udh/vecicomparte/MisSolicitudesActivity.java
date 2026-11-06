
package pe.edu.udh.vecicomparte;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MisSolicitudesActivity extends AppCompatActivity {

    private LinearLayout contenedorSolicitudes;

    private final String[][] solicitudes = {
            {"Taladro eléctrico", "Pendiente", "10/11/2026"},
            {"Bicicleta", "Aprobada", "12/11/2026"},
            {"Escalera", "Rechazada", "15/11/2026"}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mis_solicitudes);

        contenedorSolicitudes =
                findViewById(R.id.contenedorSolicitudes);

        mostrarSolicitudes();
    }

    private void mostrarSolicitudes() {

        contenedorSolicitudes.removeAllViews();

        for (String[] solicitud : solicitudes) {

            String objeto = solicitud[0];
            String estado = solicitud[1];
            String fecha = solicitud[2];

            LinearLayout tarjeta = new LinearLayout(this);
            tarjeta.setOrientation(LinearLayout.VERTICAL);
            tarjeta.setPadding(32, 24, 32, 24);
            tarjeta.setBackgroundColor(Color.WHITE);

            LinearLayout.LayoutParams parametros =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            parametros.setMargins(0, 0, 0, 20);
            tarjeta.setLayoutParams(parametros);

            TextView titulo = new TextView(this);
            titulo.setText(objeto);
            titulo.setTextSize(20);
            titulo.setTypeface(null, Typeface.BOLD);
            titulo.setTextColor(Color.rgb(103, 58, 183));

            TextView tvEstado = new TextView(this);
            tvEstado.setText("Estado: " + estado);
            tvEstado.setTextSize(16);

            if (estado.equals("Aprobada")) {
                tvEstado.setTextColor(Color.rgb(46, 125, 50));
            } else if (estado.equals("Rechazada")) {
                tvEstado.setTextColor(Color.RED);
            } else {
                tvEstado.setTextColor(Color.rgb(230, 126, 34));
            }

            TextView tvFecha = new TextView(this);
            tvFecha.setText("Fecha: " + fecha);
            tvFecha.setTextSize(15);
            tvFecha.setTextColor(Color.DKGRAY);

            tarjeta.addView(titulo);
            tarjeta.addView(tvEstado);
            tarjeta.addView(tvFecha);

            contenedorSolicitudes.addView(tarjeta);
        }
    }
}
