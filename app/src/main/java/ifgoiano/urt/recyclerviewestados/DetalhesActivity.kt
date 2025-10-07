package ifgoiano.urt.recyclerviewestados

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ifgoiano.urt.recyclerviewestados.model.Estado

class DetalhesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalhes)

        val estado = intent.getParcelableExtra<Estado>(MainActivity.CHAVE_ESTADO_SELECIONADO)

        if (estado != null){
            val bandeiraDetalhe = findViewById<ImageView>(R.id.bandeira)
            val nomeDetalhe = findViewById<TextView>(R.id.nome)
            val capitalDetalhe = findViewById<TextView>(R.id.capital)
            val populacaoDetalhe = findViewById<TextView>(R.id.populacao)
            val regiaoDetalhe = findViewById<TextView>(R.id.regiao)

            bandeiraDetalhe.setImageResource(estado.bandeira)
            nomeDetalhe.text = estado.nome
            capitalDetalhe.text = estado.capital
            populacaoDetalhe.text = estado.populacao
            regiaoDetalhe.text = estado.regiao
        }
    }
}