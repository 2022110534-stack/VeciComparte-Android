
package pe.edu.udh.vecicomparte;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

import pe.edu.udh.vecicomparte.model.DatabaseHelper;

public class SolicitudPrestamoActivity extends AppCompatActivity {

    private EditText etFechaInicio, etFechaFin, etMotivo;
    private TextView tvObjetoSolicitud;
    private Button btnEnviarSolicitud;

    private Calendar fechaInicio;
    private Calendar fechaFin;

    private DatabaseHelper databaseHelper;
    private String nombreObjeto;

    private final SimpleDateFormat formato =
            new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_solicitud_prestamo);

        databaseHelper = new DatabaseHelper(this);

        tvObjetoSolicitud = findViewById(R.id.tvObjetoSolicitud);
        etFechaInicio = findViewById(R.id.etFechaInicio);
        etFechaFin = findViewById(R.id.etFechaFin);
        etMotivo = findViewById(R.id.etMotivo);
        btnEnviarSolicitud = findViewById(R.id.btnEnviarSolicitud);

        nombreObjeto = getIntent().getStringExtra("nombre");

        tvObjetoSolicitud.setText(
                "Objeto: " + (nombreObjeto != null
                        ? nombreObjeto : "No especificado")
        );

        etFechaInicio.setOnClickListener(v -> seleccionarFecha(true));
        etFechaFin.setOnClickListener(v -> seleccionarFecha(false));

        btnEnviarSolicitud.setOnClickListener(v -> guardarSolicitud());
    }

    private void seleccionarFecha(boolean esInicio) {

        Calendar hoy = Calendar.getInstance();

        DatePickerDialog dialogo = new DatePickerDialog(
                this,
                (view, anio, mes, dia) -> {

                    Calendar seleccionada = Calendar.getInstance();
                    seleccionada.set(anio, mes, dia, 0, 0, 0);
                    seleccionada.set(Calendar.MILLISECOND, 0);

                    if (esInicio) {

                        fechaInicio = seleccionada;

                        etFechaInicio.setText(
                                formato.format(seleccionada.getTime())
                        );

                        if (fechaFin != null &&
                                fechaFin.before(fechaInicio)) {

                            fechaFin = null;
                            etFechaFin.setText("");

                            Toast.makeText(
                                    this,
                                    "Seleccione nuevamente la fecha de devolución",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }

                    } else {

                        if (fechaInicio != null &&
                                seleccionada.before(fechaInicio)) {

                            Toast.makeText(
                                    this,
                                    "La devolución no puede ser anterior al inicio",
                                    Toast.LENGTH_LONG
                            ).show();
                            return;
                        }

                        fechaFin = seleccionada;

                        etFechaFin.setText(
                                formato.format(seleccionada.getTime())
                        );
                    }
                },
                hoy.get(Calendar.YEAR),
                hoy.get(Calendar.MONTH),
                hoy.get(Calendar.DAY_OF_MONTH)
        );

        Calendar minimo = Calendar.getInstance();
        minimo.set(Calendar.HOUR_OF_DAY, 0);
        minimo.set(Calendar.MINUTE, 0);
        minimo.set(Calendar.SECOND, 0);
        minimo.set(Calendar.MILLISECOND, 0);

        if (!esInicio && fechaInicio != null &&
                fechaInicio.after(minimo)) {
            minimo = (Calendar) fechaInicio.clone();
        }

        dialogo.getDatePicker().setMinDate(minimo.getTimeInMillis());
        dialogo.show();
    }

    private void guardarSolicitud() {

        if (nombreObjeto == null ||
                nombreObjeto.trim().isEmpty()) {

            Toast.makeText(
                    this,
                    "No se ha seleccionado un objeto",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        if (fechaInicio == null) {

            etFechaInicio.setError("Seleccione la fecha de inicio");

            Toast.makeText(
                    this,
                    "Seleccione la fecha de inicio",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        if (fechaFin == null) {

            etFechaFin.setError("Seleccione la fecha de devolución");

            Toast.makeText(
                    this,
                    "Seleccione la fecha de devolución",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        Calendar hoy = Calendar.getInstance();
        hoy.set(Calendar.HOUR_OF_DAY, 0);
        hoy.set(Calendar.MINUTE, 0);
        hoy.set(Calendar.SECOND, 0);
        hoy.set(Calendar.MILLISECOND, 0);

        if (fechaInicio.before(hoy)) {

            Toast.makeText(
                    this,
                    "La fecha de inicio no puede ser anterior a hoy",
                    Toast.LENGTH_LONG
            ).show();
            return;
        }

        if (fechaFin.before(fechaInicio)) {

            Toast.makeText(
                    this,
                    "La devolución no puede ser anterior al inicio",
                    Toast.LENGTH_LONG
            ).show();
            return;
        }

        String motivo = etMotivo.getText().toString().trim();

        if (motivo.isEmpty()) {

            etMotivo.setError("Ingrese el motivo del préstamo");
            etMotivo.requestFocus();
            return;
        }

        if (motivo.length() < 10) {

            etMotivo.setError(
                    "El motivo debe tener al menos 10 caracteres"
            );

            etMotivo.requestFocus();
            return;
        }

        long resultado = databaseHelper.guardarSolicitud(
                nombreObjeto,
                formato.format(fechaInicio.getTime()),
                formato.format(fechaFin.getTime()),
                motivo
        );

        if (resultado != -1) {

            Toast.makeText(
                    this,
                    "Solicitud enviada correctamente",
                    Toast.LENGTH_LONG
            ).show();

            finish();

        } else {

            Toast.makeText(
                    this,
                    "Error al guardar la solicitud",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    @Override
    protected void onDestroy() {

        if (databaseHelper != null) {
            databaseHelper.close();
        }

        super.onDestroy();
    }
}
