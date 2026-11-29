
package pe.edu.udh.vecicomparte;

import android.content.SharedPreferences;
import android.database.sqlite.SQLiteConstraintException;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import pe.edu.udh.vecicomparte.model.DatabaseHelper;

public class PerfilActivity extends AppCompatActivity {

    private EditText etPerfilNombre;
    private EditText etPerfilCorreo;
    private EditText etPerfilTelefono;
    private EditText etPerfilBarrio;
    private Button btnGuardarPerfil;

    private DatabaseHelper databaseHelper;
    private int usuarioId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil);

        etPerfilNombre = findViewById(R.id.etPerfilNombre);
        etPerfilCorreo = findViewById(R.id.etPerfilCorreo);
        etPerfilTelefono = findViewById(R.id.etPerfilTelefono);
        etPerfilBarrio = findViewById(R.id.etPerfilBarrio);
        btnGuardarPerfil = findViewById(R.id.btnGuardarPerfil);

        databaseHelper = new DatabaseHelper(this);

        SharedPreferences preferencias = getSharedPreferences(
                "VeciComparteSesion",
                MODE_PRIVATE
        );

        usuarioId = preferencias.getInt("usuarioId", -1);

        if (usuarioId == -1) {
            Toast.makeText(
                    this,
                    "Primero debe registrar un usuario",
                    Toast.LENGTH_LONG
            ).show();

            btnGuardarPerfil.setEnabled(false);
            finish();
            return;
        }

        cargarPerfil();

        btnGuardarPerfil.setOnClickListener(v -> validarYGuardarPerfil());
    }

    private void cargarPerfil() {

        String[] usuario = databaseHelper.obtenerUsuarioPorId(usuarioId);

        if (usuario == null) {
            Toast.makeText(
                    this,
                    "No se encontró el usuario registrado",
                    Toast.LENGTH_LONG
            ).show();

            btnGuardarPerfil.setEnabled(false);
            finish();
            return;
        }

        etPerfilNombre.setText(usuario[1]);
        etPerfilCorreo.setText(usuario[2]);
        etPerfilBarrio.setText(usuario[3]);
        etPerfilTelefono.setText(usuario[4]);
    }

    private void validarYGuardarPerfil() {

        String nombre = etPerfilNombre.getText().toString().trim();
        String correo = etPerfilCorreo.getText().toString().trim();
        String telefono = etPerfilTelefono.getText().toString().trim();
        String barrio = etPerfilBarrio.getText().toString().trim();

        if (nombre.length() < 3) {
            etPerfilNombre.setError(
                    "El nombre debe tener mínimo 3 caracteres"
            );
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

        btnGuardarPerfil.setEnabled(false);

        new Thread(() -> {
            try {
                int resultado = databaseHelper.actualizarPerfil(
                        usuarioId,
                        nombre,
                        correo,
                        telefono,
                        barrio
                );

                runOnUiThread(() -> {
                    btnGuardarPerfil.setEnabled(true);

                    if (resultado > 0) {
                        Toast.makeText(
                                this,
                                "Perfil actualizado correctamente",
                                Toast.LENGTH_LONG
                        ).show();
                    } else {
                        Toast.makeText(
                                this,
                                "No se pudo actualizar. Verifique que el correo no esté registrado por otro usuario",
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });

            } catch (Exception e) {
                runOnUiThread(() -> {
                    btnGuardarPerfil.setEnabled(true);

                    Toast.makeText(
                            this,
                            "Error al actualizar el perfil",
                            Toast.LENGTH_LONG
                    ).show();
                });
            }
        }).start();
    }

    @Override
    protected void onDestroy() {
        if (databaseHelper != null) {
            databaseHelper.close();
        }

        super.onDestroy();
    }
}
