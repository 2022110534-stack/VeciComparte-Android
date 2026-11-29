
package pe.edu.udh.vecicomparte;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.Locale;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

import pe.edu.udh.vecicomparte.model.DatabaseHelper;

public class LoginActivity extends AppCompatActivity {

    private EditText etLoginCorreo;
    private EditText etLoginContrasena;
    private Button btnIniciarSesion;
    private TextView tvIrRegistro;

    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etLoginCorreo = findViewById(R.id.etLoginCorreo);
        etLoginContrasena = findViewById(R.id.etLoginContrasena);
        btnIniciarSesion = findViewById(R.id.btnIniciarSesion);
        tvIrRegistro = findViewById(R.id.tvIrRegistro);

        databaseHelper = new DatabaseHelper(this);

        btnIniciarSesion.setOnClickListener(v -> iniciarSesion());

        tvIrRegistro.setOnClickListener(v -> {
            Intent intent = new Intent(
                    LoginActivity.this,
                    RegistroActivity.class
            );
            startActivity(intent);
        });
    }

    private void iniciarSesion() {

        String correo = etLoginCorreo.getText()
                .toString()
                .trim()
                .toLowerCase(Locale.ROOT);

        String contrasena = etLoginContrasena.getText()
                .toString();

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etLoginCorreo.setError("Ingrese un correo válido");
            etLoginCorreo.requestFocus();
            return;
        }

        if (contrasena.isEmpty()) {
            etLoginContrasena.setError("Ingrese su contraseña");
            etLoginContrasena.requestFocus();
            return;
        }

        btnIniciarSesion.setEnabled(false);

        new Thread(() -> {
            try {

                String[] credenciales =
                        databaseHelper.obtenerCredencialesPorCorreo(correo);

                boolean accesoPermitido = false;
                int idUsuario = -1;

                if (credenciales != null) {

                    idUsuario = Integer.parseInt(credenciales[0]);

                    accesoPermitido = verificarContrasena(
                            contrasena,
                            credenciales[1]
                    );
                }

                final boolean accesoFinal = accesoPermitido;
                final int usuarioFinal = idUsuario;

                runOnUiThread(() -> {
                    btnIniciarSesion.setEnabled(true);

                    if (accesoFinal) {

                        SharedPreferences preferencias =
                                getSharedPreferences(
                                        "VeciComparteSesion",
                                        MODE_PRIVATE
                                );

                        preferencias.edit()
                                .putInt("usuarioId", usuarioFinal)
                                .apply();

                        Toast.makeText(
                                this,
                                "Inicio de sesión correcto",
                                Toast.LENGTH_LONG
                        ).show();

                        Intent intent = new Intent(
                                LoginActivity.this,
                                MainActivity.class
                        );

                        intent.addFlags(
                                Intent.FLAG_ACTIVITY_CLEAR_TOP |
                                        Intent.FLAG_ACTIVITY_NEW_TASK
                        );

                        startActivity(intent);
                        finish();

                    } else {

                        etLoginContrasena.setText("");

                        Toast.makeText(
                                this,
                                "Correo o contraseña incorrectos",
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });

            } catch (Exception e) {

                runOnUiThread(() -> {
                    btnIniciarSesion.setEnabled(true);

                    Toast.makeText(
                            this,
                            "Error al iniciar sesión",
                            Toast.LENGTH_LONG
                    ).show();
                });
            }

        }).start();
    }

    private boolean verificarContrasena(
            String contrasena,
            String hashGuardado) throws Exception {

        if (hashGuardado == null) {
            return false;
        }

        String[] partes = hashGuardado.split(":");

        if (partes.length != 4) {
            return false;
        }

        if (!partes[0].equals("pbkdf2_sha256")) {
            return false;
        }

        int iteraciones = Integer.parseInt(partes[1]);

        if (iteraciones != 120000) {
            return false;
        }

        byte[] salt = Base64.getDecoder().decode(partes[2]);
        byte[] hashOriginal = Base64.getDecoder().decode(partes[3]);

        if (salt.length != 16 || hashOriginal.length != 32) {
            return false;
        }

        PBEKeySpec spec = new PBEKeySpec(
                contrasena.toCharArray(),
                salt,
                iteraciones,
                hashOriginal.length * 8
        );

        try {

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance(
                            "PBKDF2WithHmacSHA256"
                    );

            byte[] hashCalculado =
                    factory.generateSecret(spec).getEncoded();

            return MessageDigest.isEqual(
                    hashOriginal,
                    hashCalculado
            );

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
