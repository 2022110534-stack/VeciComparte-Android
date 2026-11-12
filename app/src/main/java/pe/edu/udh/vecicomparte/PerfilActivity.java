
package pe.edu.udh.vecicomparte;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PerfilActivity extends AppCompatActivity {

    private EditText etPerfilNombre;
    private EditText etPerfilCorreo;
    private EditText etPerfilTelefono;
    private EditText etPerfilBarrio;
    private Button btnGuardarPerfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil);

        etPerfilNombre = findViewById(R.id.etPerfilNombre);
        etPerfilCorreo = findViewById(R.id.etPerfilCorreo);
        etPerfilTelefono = findViewById(R.id.etPerfilTelefono);
        etPerfilBarrio = findViewById(R.id.etPerfilBarrio);
        btnGuardarPerfil = findViewById(R.id.btnGuardarPerfil);

        btnGuardarPerfil.setOnClickListener(v -> validarPerfil());
    }

    private void validarPerfil() {

        String nombre = etPerfilNombre.getText().toString().trim();
        String correo = etPerfilCorreo.getText().toString().trim();
        String telefono = etPerfilTelefono.getText().toString().trim();
        String barrio = etPerfilBarrio.getText().toString().trim();

        if (nombre.isEmpty()) {
            etPerfilNombre.setError("Ingrese su nombre");
            etPerfilNombre.requestFocus();
            return;
        }

        if (nombre.length() < 3) {
            etPerfilNombre.setError("El nombre debe tener mínimo 3 caracteres");
            etPerfilNombre.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etPerfilCorreo.setError("Ingrese un correo válido");
            etPerfilCorreo.requestFocus();
            return;
        }

        if (!telefono.matches("9[0-9]{8}")) {
            etPerfilTelefono.setError(
                    "Ingrese un celular de 9 dígitos que comience con 9"
            );
            etPerfilTelefono.requestFocus();
            return;
        }

        if (barrio.isEmpty()) {
            etPerfilBarrio.setError("Ingrese su barrio");
            etPerfilBarrio.requestFocus();
            return;
        }

        Toast.makeText(
                this,
                "Datos del perfil validados correctamente",
                Toast.LENGTH_LONG
        ).show();
    }
}
