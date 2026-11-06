
package pe.edu.udh.vecicomparte;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegistroActivity extends AppCompatActivity {

    EditText etNombre, etCorreo, etContrasena, etConfirmar;
    Button btnRegistrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        etNombre = findViewById(R.id.etNombre);
        etCorreo = findViewById(R.id.etCorreo);
        etContrasena = findViewById(R.id.etContrasena);
        etConfirmar = findViewById(R.id.etConfirmar);
        btnRegistrar = findViewById(R.id.btnRegistrar);

        btnRegistrar.setOnClickListener(v -> registrarUsuario());
    }

    private void registrarUsuario() {

        String nombre = etNombre.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        String contrasena = etContrasena.getText().toString();
        String confirmar = etConfirmar.getText().toString();

        if (TextUtils.isEmpty(nombre) ||
                TextUtils.isEmpty(correo) ||
                TextUtils.isEmpty(contrasena) ||
                TextUtils.isEmpty(confirmar)) {

            Toast.makeText(this,
                    "Complete todos los campos",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS
                .matcher(correo).matches()) {
            etCorreo.setError("Correo no válido");
            return;
        }

        if (contrasena.length() < 6) {
            etContrasena.setError(
                    "Mínimo 6 caracteres");
            return;
        }

        if (!contrasena.equals(confirmar)) {
            etConfirmar.setError(
                    "Las contraseñas no coinciden");
            return;
        }

        Toast.makeText(this,
                "Formulario validado correctamente",
                Toast.LENGTH_LONG).show();
    }
}

