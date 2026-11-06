
package pe.edu.udh.vecicomparte;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnRegistrarse = findViewById(R.id.btnRegistrarse);
        Button btnExplorar = findViewById(R.id.btnExplorar);
        Button btnPublicar = findViewById(R.id.btnPublicar);
        Button btnMisSolicitudes = findViewById(R.id.btnMisSolicitudes);
        Button btnMiPerfil = findViewById(R.id.btnMiPerfil);

        btnRegistrarse.setOnClickListener(v ->
                abrirPantalla(RegistroActivity.class));

        btnExplorar.setOnClickListener(v ->
                abrirPantalla(ExplorarObjetosActivity.class));

        btnPublicar.setOnClickListener(v ->
                abrirPantalla(PublicarObjetoActivity.class));

        btnMisSolicitudes.setOnClickListener(v ->
                abrirPantalla(MisSolicitudesActivity.class));

        btnMiPerfil.setOnClickListener(v ->
                abrirPantalla(PerfilActivity.class));

        Toolbar toolbar = findViewById(R.id.toolbarPrincipal);
        setSupportActionBar(toolbar);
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
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menuExplorar) {
            abrirPantalla(ExplorarObjetosActivity.class);
            return true;
        }

        if (id == R.id.menuSolicitudes) {
            abrirPantalla(MisSolicitudesActivity.class);
            return true;
        }

        if (id == R.id.menuPerfil) {
            abrirPantalla(PerfilActivity.class);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
