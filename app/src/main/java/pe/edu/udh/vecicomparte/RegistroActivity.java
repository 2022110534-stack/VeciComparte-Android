
package pe.edu.udh.vecicomparte;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

import pe.edu.udh.vecicomparte.model.DatabaseHelper;

public class RegistroActivity extends AppCompatActivity {

    private EditText etNombre, etCorreo, etContrasena, etConfirmar;
    private Spinner spBarrio;
    private CheckBox cbTerminos;
    private Button btnRegistrar;
    private DatabaseHelper databaseHelper;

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

        databaseHelper = new DatabaseHelper(this);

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

        if (nombre.length() < 3) {
            etNombre.setError("Ingrese un nombre de mínimo 3 caracteres");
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
            Toast.makeText(
                    this,
                    "Seleccione un barrio",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        if (!cbTerminos.isChecked()) {
            Toast.makeText(
                    this,
                    "Debe aceptar los términos",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        btnRegistrar.setEnabled(false);

        String barrio = spBarrio.getSelectedItem().toString();

        new Thread(() -> {
            try {

                if (databaseHelper.existeCorreo(correo)) {
                    runOnUiThread(() -> {
                        btnRegistrar.setEnabled(true);
                        etCorreo.setError("Este correo ya está registrado");
                        etCorreo.requestFocus();
                    });
                    return;
                }

                String hash = generarHash(contrasena);

                long resultado = databaseHelper.guardarUsuario(
                        nombre,
                        correo,
                        hash,
                        barrio
                );

                runOnUiThread(() -> {
                    btnRegistrar.setEnabled(true);

                    if (resultado != -1) {

                        SharedPreferences preferencias = getSharedPreferences(
                                "VeciComparteSesion",
                                MODE_PRIVATE
                        );

                        preferencias.edit()
                                .putInt("usuarioId", (int) resultado)
                                .apply();

                        Toast.makeText(
                                this,
                                "Usuario registrado correctamente",
                                Toast.LENGTH_LONG
                        ).show();

                        finish();

                    } else {
                        etCorreo.setError(
                                "No se pudo registrar. Verifique el correo"
                        );
                        etCorreo.requestFocus();
                    }
                });

            } catch (Exception e) {
                runOnUiThread(() -> {
                    btnRegistrar.setEnabled(true);

                    Toast.makeText(
                            this,
                            "Error al guardar el usuario",
                            Toast.LENGTH_LONG
                    ).show();
                });
            }
        }).start();
    }

    private String generarHash(String contrasena) throws Exception {

        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        PBEKeySpec spec = new PBEKeySpec(
                contrasena.toCharArray(),
                salt,
                120000,
                256
        );

        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance(
                    "PBKDF2WithHmacSHA256"
            );

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return "pbkdf2_sha256:120000:" +
                    Base64.getEncoder().encodeToString(salt) + ":" +
                    Base64.getEncoder().encodeToString(hash);

        } finally {
            spec.clearPassword();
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
