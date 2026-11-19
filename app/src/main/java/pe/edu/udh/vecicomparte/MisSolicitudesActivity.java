
package pe.edu.udh.vecicomparte;

import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import pe.edu.udh.vecicomparte.model.DatabaseHelper;

public class MisSolicitudesActivity extends AppCompatActivity {

    private LinearLayout contenedorSolicitudes;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mis_solicitudes);

        contenedorSolicitudes = findViewById(R.id.contenedorSolicitudes);
        databaseHelper = new DatabaseHelper(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        mostrarSolicitudes();
    }

    private void mostrarSolicitudes() {

        contenedorSolicitudes.removeAllViews();

        List<String[]> solicitudes = databaseHelper.obtenerSolicitudes();

        if (solicitudes.isEmpty()) {

            TextView mensaje = new TextView(this);
            mensaje.setText("Todavía no tienes solicitudes de préstamo.");
            mensaje.setTextSize(16);
            mensaje.setTextColor(Color.DKGRAY);
            mensaje.setPadding(0, 24, 0, 0);

            contenedorSolicitudes.addView(mensaje);
            return;
        }

        for (String[] solicitud : solicitudes) {

            int idSolicitud = Integer.parseInt(solicitud[0]);
            String objeto = solicitud[1];
            String fechaInicio = solicitud[2];
            String fechaFin = solicitud[3];
            String motivo = solicitud[4];
            String estado = solicitud[5];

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

            if (estado.equalsIgnoreCase("Aprobada")) {
                tvEstado.setTextColor(Color.rgb(46, 125, 50));
            } else if (estado.equalsIgnoreCase("Rechazada")) {
                tvEstado.setTextColor(Color.RED);
            } else {
                tvEstado.setTextColor(Color.rgb(230, 126, 34));
            }

            TextView tvFechaInicio = new TextView(this);
            tvFechaInicio.setText("Inicio: " + fechaInicio);
            tvFechaInicio.setTextSize(15);
            tvFechaInicio.setTextColor(Color.DKGRAY);

            TextView tvFechaFin = new TextView(this);
            tvFechaFin.setText("Devolución: " + fechaFin);
            tvFechaFin.setTextSize(15);
            tvFechaFin.setTextColor(Color.DKGRAY);

            TextView tvMotivo = new TextView(this);
            tvMotivo.setText("Motivo: " + motivo);
            tvMotivo.setTextSize(15);
            tvMotivo.setTextColor(Color.DKGRAY);

            tarjeta.addView(titulo);
            tarjeta.addView(tvEstado);
            tarjeta.addView(tvFechaInicio);
            tarjeta.addView(tvFechaFin);
            tarjeta.addView(tvMotivo);

            if (estado.equalsIgnoreCase("Pendiente")) {

                LinearLayout contenedorBotones = new LinearLayout(this);
                contenedorBotones.setOrientation(LinearLayout.HORIZONTAL);

                contenedorBotones.setPadding(0, 20, 0, 0);

                Button btnAprobar = new Button(this);
                btnAprobar.setText("APROBAR");
                btnAprobar.setTextColor(Color.WHITE);
                btnAprobar.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(
                                Color.rgb(46, 125, 50)
                        )
                );

                Button btnRechazar = new Button(this);
                btnRechazar.setText("RECHAZAR");
                btnRechazar.setTextColor(Color.WHITE);
                btnRechazar.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(
                                Color.rgb(198, 40, 40)
                        )
                );

                LinearLayout.LayoutParams parametrosBoton =
                        new LinearLayout.LayoutParams(
                                0,
                                LinearLayout.LayoutParams.WRAP_CONTENT,
                                1
                        );

                parametrosBoton.setMargins(0, 0, 8, 0);
                contenedorBotones.addView(btnAprobar, parametrosBoton);

                LinearLayout.LayoutParams parametrosRechazar =
                        new LinearLayout.LayoutParams(
                                0,
                                LinearLayout.LayoutParams.WRAP_CONTENT,
                                1
                        );

                parametrosRechazar.setMargins(8, 0, 0, 0);
                contenedorBotones.addView(btnRechazar, parametrosRechazar);

                btnAprobar.setOnClickListener(v ->
                        confirmarCambio(idSolicitud, "Aprobada")
                );

                btnRechazar.setOnClickListener(v ->
                        confirmarCambio(idSolicitud, "Rechazada")
                );

                tarjeta.addView(contenedorBotones);
            }

            contenedorSolicitudes.addView(tarjeta);
        }
    }

    private void confirmarCambio(int idSolicitud, String nuevoEstado) {

        String mensaje;

        if (nuevoEstado.equals("Aprobada")) {
            mensaje = "¿Deseas aprobar esta solicitud de préstamo?";
        } else {
            mensaje = "¿Deseas rechazar esta solicitud de préstamo?";
        }

        new AlertDialog.Builder(this)
                .setTitle("Confirmar solicitud")
                .setMessage(mensaje)
                .setPositiveButton("CONFIRMAR", (dialog, which) -> {

                    int resultado = databaseHelper.actualizarEstadoSolicitud(
                            idSolicitud,
                            nuevoEstado
                    );

                    if (resultado > 0) {

                        Toast.makeText(
                                this,
                                "Solicitud " + nuevoEstado.toLowerCase() + " correctamente",
                                Toast.LENGTH_SHORT
                        ).show();

                        mostrarSolicitudes();

                    } else {

                        Toast.makeText(
                                this,
                                "No se pudo actualizar la solicitud",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                })
                .setNegativeButton("CANCELAR", null)
                .show();
    }

    @Override
    protected void onDestroy() {

        if (databaseHelper != null) {
            databaseHelper.close();
        }

        super.onDestroy();
    }
}
