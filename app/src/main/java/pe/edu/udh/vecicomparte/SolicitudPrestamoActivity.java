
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

public class SolicitudPrestamoActivity extends AppCompatActivity {

    private EditText etFechaInicio, etFechaFin, etMotivo;
    private TextView tvObjetoSolicitud;
    private Button btnEnviarSolicitud;

    private Calendar fechaInicio;
    private Calendar fechaFin;

    private final SimpleDateFormat formato =
            new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_solicitud_prestamo);

        tvObjetoSolicitud = findViewById(R.id.tvObjetoSolicitud);
        etFechaInicio = findViewById(R.id.etFechaInicio);
        etFechaFin = findViewById(R.id.etFechaFin);
        etMotivo = findViewById(R.id.etMotivo);
        btnEnviarSolicitud = findViewById(R.id.btnEnviarSolicitud);

        String objeto = getIntent().getStringExtra("nombre");

        tvObjetoSolicitud.setText(
                "Objeto: " + (objeto != null ? objeto : "No especificado")
        );

        etFechaInicio.setOnClickListener(v -> seleccionarFecha(true));
        etFechaFin.setOnClickListener(v -> seleccionarFecha(false));

        btnEnviarSolicitud.setOnClickListener(v -> validarSolicitud());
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
                        etFechaInicio.setText(formato.format(
                                seleccionada.getTime()));
                    } else {
                        fechaFin = seleccionada;
                        etFechaFin.setText(formato.format(
                                seleccionada.getTime()));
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

        dialogo.getDatePicker().setMinDate(minimo.getTimeInMillis());
        dialogo.show();
    }

    private void validarSolicitud() {

        if (fechaInicio == null || fechaFin == null) {
            Toast.makeText(this,
                    "Seleccione ambas fechas",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (fechaFin.before(fechaInicio)) {
            Toast.makeText(this,
                    "La devolución no puede ser anterior al inicio",
                    Toast.LENGTH_LONG).show();
            return;
        }

        String motivo = etMotivo.getText().toString().trim();

        if (motivo.isEmpty()) {
            etMotivo.setError("Ingrese el motivo del préstamo");
            etMotivo.requestFocus();
            return;
        }

        Toast.makeText(this,
                "Solicitud validada correctamente (simulación)",
                Toast.LENGTH_LONG).show();
    }
}
