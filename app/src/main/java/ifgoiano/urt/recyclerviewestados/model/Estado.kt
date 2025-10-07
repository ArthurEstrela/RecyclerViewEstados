package ifgoiano.urt.recyclerviewestados.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Estado(
    val bandeira: Int,
    val nome: String,
    val capital: String,
    val populacao: String,
    val regiao: String,
) : Parcelable
