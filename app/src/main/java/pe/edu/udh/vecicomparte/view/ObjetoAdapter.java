
package pe.edu.udh.vecicomparte.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import pe.edu.udh.vecicomparte.R;
import pe.edu.udh.vecicomparte.model.Objeto;

public class ObjetoAdapter
        extends RecyclerView.Adapter<ObjetoAdapter.ObjetoViewHolder> {

    public interface OnObjetoClickListener {
        void onObjetoClick(Objeto objeto);
    }

    private final List<Objeto> objetos;
    private final OnObjetoClickListener listener;

    public ObjetoAdapter(
            List<Objeto> objetos,
            OnObjetoClickListener listener
    ) {
        this.objetos = objetos;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ObjetoViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType
    ) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_objeto, parent, false);

        return new ObjetoViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ObjetoViewHolder holder, int position
    ) {
        Objeto objeto = objetos.get(position);

        holder.tvNombre.setText(objeto.getNombre());
        holder.tvCategoria.setText(
                holder.itemView.getContext().getString(
                        R.string.formato_categoria,
                        objeto.getCategoria()
                )
        );

        holder.tvUbicacion.setText(
                holder.itemView.getContext().getString(
                        R.string.formato_ubicacion,
                        objeto.getUbicacion()
                )
        );

        holder.itemView.setOnClickListener(
                v -> listener.onObjetoClick(objeto)
        );
    }

    @Override
    public int getItemCount() {
        return objetos.size();
    }

    public static class ObjetoViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvNombre, tvCategoria, tvUbicacion;

        public ObjetoViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNombre = itemView.findViewById(R.id.tvNombreObjeto);
            tvCategoria = itemView.findViewById(R.id.tvCategoriaObjeto);
            tvUbicacion = itemView.findViewById(R.id.tvUbicacionObjeto);
        }
    }
}
