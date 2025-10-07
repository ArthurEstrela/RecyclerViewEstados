package ifgoiano.urt.recyclerviewestados.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import ifgoiano.urt.recyclerviewestados.R
import ifgoiano.urt.recyclerviewestados.model.Estado
import org.w3c.dom.Text

class AdapterEstado(private val context: Context, private val estados: MutableList<Estado>, private val onItemClick: (Estado) -> Unit): RecyclerView.Adapter<AdapterEstado.EstadoViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): EstadoViewHolder {
        val itemLista = LayoutInflater.from(context).inflate(R.layout.estado_item,parent,false)
        val holder = EstadoViewHolder(itemLista)
        return holder
    }

    override fun onBindViewHolder(holder: EstadoViewHolder, position: Int) {
        val estado = estados[position]

        holder.bandeira.setImageResource(estados[position].bandeira)
        holder.nome.text = estados[position].nome

        holder.itemView.setOnClickListener {
            onItemClick(estado)
        }
    }

    override fun getItemCount(): Int = estados.size

    inner class EstadoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val bandeira = itemView.findViewById<ImageView>(R.id.bandeiraEstado)
        val nome = itemView.findViewById<TextView>(R.id.nomeEstado)
    }
}