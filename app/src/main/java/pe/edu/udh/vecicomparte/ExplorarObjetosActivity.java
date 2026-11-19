
package pe.edu.udh.vecicomparte;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import pe.edu.udh.vecicomparte.controller.ObjetoController;
import pe.edu.udh.vecicomparte.model.DatabaseHelper;
import pe.edu.udh.vecicomparte.model.Objeto;
import pe.edu.udh.vecicomparte.view.ObjetoAdapter;

public class ExplorarObjetosActivity extends AppCompatActivity {

    private RecyclerView recyclerObjetos;
    private ObjetoAdapter adaptador;
    private DatabaseHelper databaseHelper;
    private final List<Objeto> objetos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explorar_objetos);

        recyclerObjetos = findViewById(R.id.recyclerObjetos);
        recyclerObjetos.setLayoutManager(
                new LinearLayoutManager(this)
        );

        databaseHelper = new DatabaseHelper(this);

        adaptador = new ObjetoAdapter(
                objetos,
                objeto -> {
                    Intent intent = new Intent(
                            ExplorarObjetosActivity.this,
                            DetalleObjetoActivity.class
                    );



                    intent.putExtra("idObjeto", objeto.getId());
                    intent.putExtra("nombre", objeto.getNombre());
                    intent.putExtra("categoria", objeto.getCategoria());
                    intent.putExtra("ubicacion", objeto.getUbicacion());
                    intent.putExtra("descripcion", objeto.getDescripcion());
                    intent.putExtra("estado", objeto.getEstado());
                    intent.putExtra("disponible", objeto.isDisponible());

                    startActivity(intent);
                }
        );

        recyclerObjetos.setAdapter(adaptador);
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarObjetos();
    }

    private void cargarObjetos() {

        objetos.clear();

        ObjetoController controlador = new ObjetoController();
        objetos.addAll(controlador.obtenerObjetos());

        objetos.addAll(databaseHelper.obtenerObjetos());

        adaptador.notifyDataSetChanged();
    }

    @Override
    protected void onDestroy() {
        if (databaseHelper != null) {
            databaseHelper.close();
        }
        super.onDestroy();
    }
}

