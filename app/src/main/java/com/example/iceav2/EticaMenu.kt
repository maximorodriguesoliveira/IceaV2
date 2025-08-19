package com.example.iceav2

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class EticaMenu : ComponentActivity() {
    private lateinit var adapter: EticaAdapter
    private lateinit var codigos: List<DataEtica> // Lista completa de hinos
    private lateinit var codigosFiltrados: MutableList<DataEtica> // Lista filtrada

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.etica_menu)

        val searchView: androidx.appcompat.widget.SearchView = findViewById(R.id.search_view_etica)
        searchView.queryHint = "Pesquise trecho do código de ética"
        searchView.setIconifiedByDefault(false) // Expande o SearchView ao iniciar
        searchView.isFocusable = false // Evita abrir o teclado imediatamente
        searchView.clearFocus() // Remove o foco inicial do SearchView

        val recyclerView: RecyclerView = findViewById(R.id.recycler_view_etica)

        // Inicializa a lista de hinos
        codigos = CodigosMenuScreen(this)
        codigosFiltrados = codigos.toMutableList()

        // Configura o Adapter
        adapter = EticaAdapter(codigosFiltrados) { codigoSelecionado ->
            val intent = Intent(this, Etica::class.java).apply {
                putExtra("ETICA_TITULO", codigoSelecionado.titulo)
                putExtra("ETICA_TEXTO", codigoSelecionado.texto)
            }
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Adiciona a lógica de busca
        searchView.setOnQueryTextListener(object : androidx.appcompat.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filtrarCodigos(newText)
                return true
            }
        })
    }

    // Método que filtra os hinos
    private fun filtrarCodigos(query: String?) {
        codigosFiltrados.clear()
        if (query.isNullOrBlank()) {
            codigosFiltrados.addAll(codigos)
        } else {
            val textoBusca = query.lowercase()

            codigos.forEach { codigo ->
                if (codigo.titulo.contains(textoBusca) ||
                    codigo.texto.lowercase().contains(textoBusca)
                ) {
                    codigosFiltrados.add(codigo)
                }
            }
        }
        adapter.notifyDataSetChanged() // Atualiza a lista exibida
    }

    // Método que retorna a lista de hinos
    private fun CodigosMenuScreen(context: Context): List<DataEtica> {
        return listOf(
            DataEtica(context.getString(R.string.etica_pretit), context.getString(R.string.etica_pretxt)),
            DataEtica(context.getString(R.string.etica_igrtit), context.getString(R.string.etica_igrtxt)),
            DataEtica(context.getString(R.string.etica_lartit), context.getString(R.string.etica_lartxt)),
            DataEtica(context.getString(R.string.etica_soctit), context.getString(R.string.etica_soctxt)),
            DataEtica(context.getString(R.string.etica_coltit), context.getString(R.string.etica_coltxt)),
            DataEtica(context.getString(R.string.etica_igrstit), context.getString(R.string.etica_igrstxt)),
            DataEtica(context.getString(R.string.etica_gertit), context.getString(R.string.etica_gertxt))
        )
    }
}

class EticaAdapter(private val codigos: List<DataEtica>, private val onClick: (DataEtica) -> Unit) :
    RecyclerView.Adapter<EticaAdapter.CodigoViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CodigoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.hino_item, parent, false)
        return CodigoViewHolder(view)
    }

    override fun onBindViewHolder(holder: CodigoViewHolder, position: Int) {
        holder.bind(codigos[position], onClick)
    }

    override fun getItemCount(): Int = codigos.size

    class CodigoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val eticaTitulo: TextView = itemView.findViewById(R.id.hino_nome)

        fun bind(hino: DataEtica, onClick: (DataEtica) -> Unit) {
            eticaTitulo.text = hino.titulo
            itemView.setOnClickListener { onClick(hino) }
        }
    }
}

