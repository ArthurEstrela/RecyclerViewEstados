package ifgoiano.urt.recyclerviewestados

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ifgoiano.urt.recyclerviewestados.Adapter.AdapterEstado
import ifgoiano.urt.recyclerviewestados.model.Estado

class MainActivity : AppCompatActivity() {

    companion object {
        const val CHAVE_ESTADO_SELECIONADO = "estado_selecionado"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val recyclerView_estados = findViewById<RecyclerView>(R.id.recyclerView_estados)
        recyclerView_estados.layoutManager = LinearLayoutManager(this,)
        recyclerView_estados.setHasFixedSize(true)

        val listaEstados: MutableList<Estado> = mutableListOf()
        val adapterEstado = AdapterEstado(this,listaEstados) {estadoClicado ->
            abrirDetalhesDoEstado(estadoClicado)
        }
        recyclerView_estados.adapter = adapterEstado

        val estado1 = Estado(R.drawable.ac, "Acre", "Rio Branco", "884.421", "Norte")
        val estado2 = Estado(R.drawable.al, "Alagoas", "Maceió", "3.351.543", "Nordeste")
        val estado3 = Estado(R.drawable.ap, "Amapá", "Macapá", "877.613", "Norte")
        val estado4 = Estado(R.drawable.am, "Amazonas", "Manaus", "4.207.714", "Norte")
        val estado5 = Estado(R.drawable.ba, "Bahia", "Salvador", "14.136.417", "Nordeste")
        val estado6 = Estado(R.drawable.ce, "Ceará", "Fortaleza", "9.240.580", "Nordeste")
        val estado7 = Estado(R.drawable.df, "Distrito Federal", "Brasília", "3.094.325", "Centro-Oeste")
        val estado8 = Estado(R.drawable.es, "Espírito Santo", "Vitória", "4.108.508", "Sudeste")
        val estado9 = Estado(R.drawable.go, "Goiás", "Goiânia", "7.113.540", "Centro-Oeste")
        val estado10 = Estado(R.drawable.ma, "Maranhão", "São Luís", "7.153.262", "Nordeste")
        val estado11 = Estado(R.drawable.mt, "Mato Grosso", "Cuiabá", "3.658.813", "Centro-Oeste")
        val estado12 = Estado(R.drawable.ms, "Mato Grosso do Sul", "Campo Grande", "2.809.394", "Centro-Oeste")
        val estado13 = Estado(R.drawable.mg, "Minas Gerais", "Belo Horizonte", "20.538.718", "Sudeste")
        val estado14 = Estado(R.drawable.pa, "Pará", "Belém", "8.690.745", "Norte")
        val estado15 = Estado(R.drawable.pb, "Paraíba", "João Pessoa", "4.030.961", "Nordeste")
        val estado16 = Estado(R.drawable.pr, "Paraná", "Curitiba", "11.516.840", "Sul")
        val estado17 = Estado(R.drawable.pe, "Pernambuco", "Recife", "9.051.113", "Nordeste")
        val estado18 = Estado(R.drawable.pi, "Piauí", "Teresina", "3.281.480", "Nordeste")
        val estado19 = Estado(R.drawable.rj, "Rio de Janeiro", "Rio de Janeiro", "16.615.526", "Sudeste")
        val estado20 = Estado(R.drawable.rn, "Rio Grande do Norte", "Natal", "3.302.406", "Nordeste")
        val estado21 = Estado(R.drawable.rs, "Rio Grande do Sul", "Porto Alegre", "11.466.630", "Sul")
        val estado22 = Estado(R.drawable.ro, "Rondônia", "Porto Velho", "1.616.379", "Norte")
        val estado23 = Estado(R.drawable.rr, "Roraima", "Boa Vista", "652.713", "Norte")
        val estado24 = Estado(R.drawable.sc, "Santa Catarina", "Florianópolis", "7.338.473", "Sul")
        val estado25 = Estado(R.drawable.sp, "São Paulo", "São Paulo", "44.420.459", "Sudeste")
        val estado26 = Estado(R.drawable.se, "Sergipe", "Aracaju", "2.338.474", "Nordeste")
        val estado27 = Estado(R.drawable.to, "Tocantins", "Palmas", "1.607.363", "Norte")

        listaEstados.addAll(
            listOf(
                estado1, estado2, estado3, estado4, estado5, estado6, estado7, estado8, estado9, estado10,
                estado11, estado12, estado13, estado14, estado15, estado16, estado17, estado18, estado19,
                estado20, estado21, estado22, estado23, estado24, estado25, estado26, estado27
            )
        )
    }
    private fun abrirDetalhesDoEstado(estado: Estado) {
        val intent = Intent(this, DetalhesActivity::class.java)

        intent.putExtra(CHAVE_ESTADO_SELECIONADO,estado)

        startActivity(intent)
    }
}