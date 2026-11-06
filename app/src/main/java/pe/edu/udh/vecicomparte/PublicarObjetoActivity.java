
package pe.edu.udh.vecicomparte;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PublicarObjetoActivity extends AppCompatActivity {

    private EditText etNombreObjeto;
    private EditText etDescripcionObjeto;
    private EditText etUbicacionObjeto;
    private Spinner spCategoriaObjeto;
    private RadioGroup rgEstadoObjeto;
    private CheckBox cbDisponible;
    private Button btnPublicarObjeto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_publicar_objeto);

        etNombreObjeto = findViewById(R.id.etNombreObjeto);
        etDescripcionObjeto = findViewById(R.id.etDescripcionObjeto);
        etUbicacionObjeto = findViewById(R.id.etUbicacionObjeto);
        spCategoriaObjeto = findViewById(R.id.spCategoriaObjeto);
        rgEstadoObjeto = findViewById(R.id.rgEstadoObjeto);
        cbDisponible = findViewById(R.id.cbDisponible);
        btnPublicarObjeto = findViewById(R.id.btnPublicarObjeto);

        String[] categorias = {
                "Seleccione una categoría",
                "Herramientas",
                "Deportes",
                "Electrodomésticos",
                "Libros",
                "Tecnología",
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

        spCategoriaObjeto.setAdapter(adaptador);

        btnPublicarObjeto.setOnClickListener(v -> validarPublicacion());
    }

    private void validarPublicacion() {

        String nombre = etNombreObjeto.getText().toString().trim();
        String descripcion = etDescripcionObjeto.getText().toString().trim();
        String ubicacion = etUbicacionObjeto.getText().toString().trim();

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

        if (spCategoriaObjeto.getSelectedItemPosition() == 0) {
            Toast.makeText(this,
                    "Seleccione una categoría",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (ubicacion.isEmpty()) {
            etUbicacionObjeto.setError("Ingrese la ubicación");
            etUbicacionObjeto.requestFocus();
            return;
        }

        if (rgEstadoObjeto.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this,
                    "Seleccione el estado del objeto",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (!cbDisponible.isChecked()) {
            Toast.makeText(this,
                    "Confirme que el objeto está disponible",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this,
                "Publicación validada correctamente (demostración)",
                Toast.LENGTH_LONG).show();
    }
}
