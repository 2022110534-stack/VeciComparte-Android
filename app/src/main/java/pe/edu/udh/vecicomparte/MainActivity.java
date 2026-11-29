
package pe.edu.udh.vecicomparte;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    private Button btnIniciarSesionPrincipal;
    private Button btnCerrarSesion;
    private Button btnRegistrarse;
    private Button btnMiPerfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnIniciarSesionPrincipal =
                findViewById(R.id.btnIniciarSesionPrincipal);

        btnCerrarSesion =
                findViewById(R.id.btnCerrarSesion);

        btnRegistrarse =
                findViewById(R.id.btnRegistrarse);

        Button btnExplorar =
                findViewById(R.id.btnExplorar);

        Button btnPublicar =
                findViewById(R.id.btnPublicar);

        Button btnMisSolicitudes =
                findViewById(R.id.btnMisSolicitudes);

        btnMiPerfil =
                findViewById(R.id.btnMiPerfil);

        Toolbar toolbar =
                findViewById(R.id.toolbarPrincipal);

        setSupportActionBar(toolbar);

        btnIniciarSesionPrincipal.setOnClickListener(v ->
                abrirPantalla(LoginActivity.class));

        btnCerrarSesion.setOnClickListener(v ->
                cerrarSesion());

        btnRegistrarse.setOnClickListener(v ->
                abrirPantalla(RegistroActivity.class));

        btnExplorar.setOnClickListener(v ->
                abrirPantalla(ExplorarObjetosActivity.class));

        btnPublicar.setOnClickListener(v -> {
            if (verificarSesion()) {
                abrirPantalla(PublicarObjetoActivity.class);
            }
        });

        btnMisSolicitudes.setOnClickListener(v -> {
            if (verificarSesion()) {
                abrirPantalla(MisSolicitudesActivity.class);
            }
        });

        btnMiPerfil.setOnClickListener(v -> {
            if (verificarSesion()) {
                abrirPantalla(PerfilActivity.class);
            }
        });

        actualizarBotonesSesion();
    }

    @Override
    protected void onResume() {
        super.onResume();
        actualizarBotonesSesion();
    }

    private boolean haySesion() {
        SharedPreferences preferencias = getSharedPreferences(
                "VeciComparteSesion",
                MODE_PRIVATE
        );

        return preferencias.getInt("usuarioId", -1) != -1;
    }

    private boolean verificarSesion() {
        if (haySesion()) {
            return true;
        }

        Toast.makeText(
                this,
                "Primero debe iniciar sesión",
                Toast.LENGTH_SHORT
        ).show();

        abrirPantalla(LoginActivity.class);
        return false;
    }

    private void actualizarBotonesSesion() {
        boolean sesionActiva = haySesion();

        btnIniciarSesionPrincipal.setVisibility(
                sesionActiva ? Button.GONE : Button.VISIBLE
        );

        btnRegistrarse.setVisibility(
                sesionActiva ? Button.GONE : Button.VISIBLE
        );

        btnCerrarSesion.setVisibility(
                sesionActiva ? Button.VISIBLE : Button.GONE
        );
    }

    private void cerrarSesion() {
        SharedPreferences preferencias = getSharedPreferences(
                "VeciComparteSesion",
                MODE_PRIVATE
        );

        preferencias.edit()
                .remove("usuarioId")
                .apply();

        actualizarBotonesSesion();

        Toast.makeText(
                this,
                "Sesión cerrada correctamente",
                Toast.LENGTH_SHORT
        ).show();
    }

    private void abrirPantalla(Class<?> destino) {
        Intent intent = new Intent(this, destino);
        startActivity(intent);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(
            @NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menuExplorar) {
            abrirPantalla(ExplorarObjetosActivity.class);
            return true;
        }

        if (id == R.id.menuSolicitudes) {
            if (verificarSesion()) {
                abrirPantalla(MisSolicitudesActivity.class);
            }
            return true;
        }

        if (id == R.id.menuPerfil) {
            if (verificarSesion()) {
                abrirPantalla(PerfilActivity.class);
            }
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
