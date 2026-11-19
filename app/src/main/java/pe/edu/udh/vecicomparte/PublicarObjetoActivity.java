
package pe.edu.udh.vecicomparte;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import pe.edu.udh.vecicomparte.model.DatabaseHelper;
import pe.edu.udh.vecicomparte.model.Objeto;

public class PublicarObjetoActivity extends AppCompatActivity {

    private EditText etNombreObjeto;
    private EditText etDescripcionObjeto;
    private EditText etUbicacionObjeto;
    private Spinner spCategoriaObjeto;
    private RadioGroup rgEstadoObjeto;
    private CheckBox cbDisponible;
    private Button btnPublicarObjeto;

    private DatabaseHelper databaseHelper;
    private int idObjeto = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_publicar_objeto);

        databaseHelper = new DatabaseHelper(this);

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

        idObjeto = getIntent().getIntExtra("idObjeto", 0);

        if (idObjeto > 0) {

            etNombreObjeto.setText(
                    getIntent().getStringExtra("nombreObjeto")
            );

            etUbicacionObjeto.setText(
                    getIntent().getStringExtra("ubicacionObjeto")
            );

            String categoria = getIntent().getStringExtra("categoriaObjeto");

            if (categoria != null) {
                for (int i = 0; i < categorias.length; i++) {
                    if (categorias[i].equals(categoria)) {
                        spCategoriaObjeto.setSelection(i);
                        break;
                    }
                }
            }

            String descripcion = getIntent().getStringExtra("descripcionObjeto");
            String estado = getIntent().getStringExtra("estadoObjeto");
            boolean disponible = getIntent().getBooleanExtra("disponibleObjeto", true);

            etDescripcionObjeto.setText(
                    descripcion != null ? descripcion : ""
            );

            if (estado != null) {
                switch (estado) {
                    case "Nuevo":
                        rgEstadoObjeto.check(R.id.rbNuevo);
                        break;

                    case "Buen estado":
                        rgEstadoObjeto.check(R.id.rbBuenEstado);
                        break;

                    case "Usado":
                        rgEstadoObjeto.check(R.id.rbUsado);
                        break;
                }
            }

            cbDisponible.setChecked(disponible);

            btnPublicarObjeto.setText("Guardar cambios");
        }

        btnPublicarObjeto.setOnClickListener(v -> publicarObjeto());
    }

    private void publicarObjeto() {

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
            Toast.makeText(
                    this,
                    "Seleccione una categoría",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        if (ubicacion.isEmpty()) {
            etUbicacionObjeto.setError("Ingrese la ubicación");
            etUbicacionObjeto.requestFocus();
            return;
        }

        if (rgEstadoObjeto.getCheckedRadioButtonId() == -1) {
            Toast.makeText(
                    this,
                    "Seleccione el estado del objeto",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        if (!cbDisponible.isChecked()) {
            Toast.makeText(
                    this,
                    "Confirme que el objeto está disponible",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        String categoria = spCategoriaObjeto.getSelectedItem().toString();

        RadioButton radioSeleccionado = findViewById(
                rgEstadoObjeto.getCheckedRadioButtonId()
        );

        String estado = radioSeleccionado.getText().toString();
        boolean disponible = cbDisponible.isChecked();

        if (idObjeto > 0) {

            int resultado = databaseHelper.actualizarObjeto(
                    idObjeto,
                    nombre,
                    categoria,
                    ubicacion,
                    descripcion,
                    estado,
                    disponible
            );

            if (resultado > 0) {
                Toast.makeText(
                        this,
                        "Objeto actualizado correctamente",
                        Toast.LENGTH_LONG
                ).show();

                finish();
            } else {
                Toast.makeText(
                        this,
                        "No se pudo actualizar el objeto",
                        Toast.LENGTH_SHORT
                ).show();
            }

        } else {

            Objeto nuevoObjeto = new Objeto(
                    nombre,
                    categoria,
                    ubicacion,
                    descripcion,
                    estado,
                    disponible
            );

            long resultado = databaseHelper.guardarObjeto(nuevoObjeto);

            if (resultado != -1) {
                Toast.makeText(
                        this,
                        "Objeto guardado correctamente",
                        Toast.LENGTH_LONG
                ).show();

                finish();
            } else {
                Toast.makeText(
                        this,
                        "Error al guardar el objeto",
                        Toast.LENGTH_SHORT
                ).show();
            }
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
