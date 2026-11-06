
package pe.edu.udh.vecicomparte;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import pe.edu.udh.vecicomparte.controller.ObjetoController;
import pe.edu.udh.vecicomparte.model.Objeto;
import pe.edu.udh.vecicomparte.view.ObjetoAdapter;

public class ExplorarObjetosActivity extends AppCompatActivity {

    private RecyclerView recyclerObjetos;
    private ObjetoController objetoController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explorar_objetos);

        recyclerObjetos = findViewById(R.id.recyclerObjetos);

        recyclerObjetos.setLayoutManager(
                new LinearLayoutManager(this)
        );

        objetoController = new ObjetoController();

        List<Objeto> objetos =
                objetoController.obtenerObjetos();

        ObjetoAdapter adaptador = new ObjetoAdapter(
                objetos,
                objeto -> {

                    Intent intent = new Intent(
                            ExplorarObjetosActivity.this,
                            DetalleObjetoActivity.class
                    );

                    intent.putExtra(
                            "nombre",
                            objeto.getNombre()
                    );

                    intent.putExtra(
                            "categoria",
                            objeto.getCategoria()
                    );

                    intent.putExtra(
                            "ubicacion",
                            objeto.getUbicacion()
                    );

                    startActivity(intent);
                }
        );

        recyclerObjetos.setAdapter(adaptador);
    }
}
