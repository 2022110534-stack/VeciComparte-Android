
package pe.edu.udh.vecicomparte;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegistroActivity extends AppCompatActivity {

    private EditText etNombre, etCorreo, etContrasena, etConfirmar;
    private Spinner spBarrio;
    private CheckBox cbTerminos;
    private Button btnRegistrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        etNombre = findViewById(R.id.etNombre);
        etCorreo = findViewById(R.id.etCorreo);
        etContrasena = findViewById(R.id.etContrasena);
        etConfirmar = findViewById(R.id.etConfirmar);
        spBarrio = findViewById(R.id.spBarrio);
        cbTerminos = findViewById(R.id.cbTerminos);
        btnRegistrar = findViewById(R.id.btnRegistrar);

        String[] barrios = {
                "Seleccione un barrio",
                "Huánuco",
                "Amarilis",
                "Pillco Marca",
                "La Esperanza",
                "Otro"
        };

        ArrayAdapter<String> adaptador = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                barrios
        );

        adaptador.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spBarrio.setAdapter(adaptador);

        btnRegistrar.setOnClickListener(v -> validarRegistro());
    }

    private void validarRegistro() {

        String nombre = etNombre.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        String contrasena = etContrasena.getText().toString();
        String confirmar = etConfirmar.getText().toString();

        if (nombre.isEmpty()) {
            etNombre.setError("Ingrese su nombre");
            etNombre.requestFocus();
            return;
        }


        if (nombre.length() < 3) {
            etNombre.setError("El nombre debe tener mínimo 3 caracteres");
            etNombre.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreo.setError("Ingrese un correo válido");
            etCorreo.requestFocus();
            return;
        }

        if (contrasena.length() < 6) {
            etContrasena.setError("Mínimo 6 caracteres");
            etContrasena.requestFocus();
            return;
        }


        boolean tieneLetra = false;
        boolean tieneNumero = false;

        for (int i = 0; i < contrasena.length(); i++) {
            char caracter = contrasena.charAt(i);

            if (Character.isLetter(caracter)) {
                tieneLetra = true;
            }

            if (Character.isDigit(caracter)) {
                tieneNumero = true;
            }
        }

        if (!tieneLetra || !tieneNumero) {
            etContrasena.setError(
                    "La contraseña debe contener letras y números"
            );
            etContrasena.requestFocus();
            return;
        }

        if (!contrasena.equals(confirmar)) {
            etConfirmar.setError("Las contraseñas no coinciden");
            etConfirmar.requestFocus();
            return;
        }

        if (spBarrio.getSelectedItemPosition() == 0) {
            Toast.makeText(this,
                    "Seleccione un barrio",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (!cbTerminos.isChecked()) {
            Toast.makeText(this,
                    "Debe aceptar los términos",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this,
                "Registro validado correctamente (demostración)",
                Toast.LENGTH_LONG).show();
    }
}
