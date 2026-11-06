
package pe.edu.udh.vecicomparte;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PublicarObjetoActivity extends AppCompatActivity {

    private EditText etNombreObjeto;
    private EditText etDescripcionObjeto;
    private EditText etUbicacion;
    private Spinner spCategoria;
    private Button btnPublicarObjeto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_publicar_objeto);

        etNombreObjeto = findViewById(R.id.etNombreObjeto);
        etDescripcionObjeto = findViewById(R.id.etDescripcionObjeto);
        etUbicacion = findViewById(R.id.etUbicacion);
        spCategoria = findViewById(R.id.spCategoria);
        btnPublicarObjeto = findViewById(R.id.btnPublicarObjeto);

        String[] categorias = {
                "Seleccionar categoría",
                "Herramientas",
                "Electrodomésticos",
                "Deportes",
                "Libros",
                "Otros"
        };

        ArrayAdapter<String> adaptador = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categorias
        );

        adaptador.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spCategoria.setAdapter(adaptador);

        btnPublicarObjeto.setOnClickListener(v -> validarFormulario());
    }

    private void validarFormulario() {

        String nombre = etNombreObjeto.getText().toString().trim();
        String descripcion = etDescripcionObjeto.getText().toString().trim();
        String ubicacion = etUbicacion.getText().toString().trim();

        if (nombre.isEmpty()) {
            etNombreObjeto.setError("Ingrese el nombre del objeto");
            etNombreObjeto.requestFocus();
            return;
        }

        if (descripcion.isEmpty()) {
            etDescripcionObjeto.setError("Ingrese una descripción");
            etDescripcionObjeto.requestFocus();
            return;
        }

        if (spCategoria.getSelectedItemPosition() == 0) {
            Toast.makeText(this,
                    "Seleccione una categoría",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (ubicacion.isEmpty()) {
            etUbicacion.setError("Ingrese su ubicación");
            etUbicacion.requestFocus();
            return;
        }

        Toast.makeText(this,
                "Formulario validado correctamente",
                Toast.LENGTH_LONG).show();
    }
}

