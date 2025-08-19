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

class EstatutoMenu : ComponentActivity() {
    private lateinit var adapter: EstatutoAdapter
    private lateinit var artigos: List<DataEstatuto> // Lista completa de hinos
    private lateinit var artigosFiltrados: MutableList<DataEstatuto> // Lista filtrada

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.estatuto_menu)

        val searchView: androidx.appcompat.widget.SearchView = findViewById(R.id.search_view_est)
        searchView.queryHint = "Pesquise pelo trecho do Estatuto"
        searchView.setIconifiedByDefault(false) // Expande o SearchView ao iniciar
        searchView.isFocusable = false // Evita abrir o teclado imediatamente
        searchView.clearFocus() // Remove o foco inicial do SearchView

        val recyclerView: RecyclerView = findViewById(R.id.recycler_view_est)

        // Inicializa a lista de hinos
        artigos = ArtigosMenuScreen(this)
        artigosFiltrados = artigos.toMutableList()

        // Configura o Adapter
        adapter = EstatutoAdapter(artigosFiltrados) { artigoSelecionado ->
            val intent = Intent(this, Estatuto::class.java).apply {
                putExtra("ESTATUTO_CAPITULO", artigoSelecionado.capitulo)
                putExtra("ESTATUTO_DESCRICAO", artigoSelecionado.descricao)
                putExtra("ESTATUTO_TEXTO", artigoSelecionado.texto)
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
                filtrarArtigos(newText)
                return true
            }
        })
    }

    //Metodo que filtra os hinos
    private fun filtrarArtigos(query: String?) {
        artigosFiltrados.clear()
        if (query.isNullOrBlank()) {
            artigosFiltrados.addAll(artigos)
        } else {
            val textoBusca = query.lowercase()

            artigos.forEach { artigo ->
                if (artigo.capitulo.contains(textoBusca) ||
                    artigo.descricao.lowercase().contains(textoBusca) ||
                    artigo.texto.lowercase().contains(textoBusca)
                ) {
                    artigosFiltrados.add(artigo)
                }
            }
        }
        adapter.notifyDataSetChanged() // Atualiza a lista exibida
    }

    // Método que retorna a lista de hinos
    private fun ArtigosMenuScreen(context: Context): List<DataEstatuto> {
        return listOf(
            DataEstatuto(context.getString(R.string.est_cap), "", context.getString(R.string.est_apres)),
            DataEstatuto(context.getString(R.string.est_cap1), context.getString(R.string.est_desc1) , context.getString(R.string.est_txt1)),
            DataEstatuto(context.getString(R.string.est_cap2), context.getString(R.string.est_desc2), context.getString(R.string.est_txt2)),
            DataEstatuto(context.getString(R.string.est_cap3), context.getString(R.string.est_desc3), context.getString(R.string.est_txt3)),
            DataEstatuto(context.getString(R.string.est_cap4), context.getString(R.string.est_desc4), context.getString(R.string.est_txt4)),
            DataEstatuto(context.getString(R.string.est_cap5), context.getString(R.string.est_desc5), context.getString(R.string.est_txt5)),
            DataEstatuto(context.getString(R.string.est_cap6), context.getString(R.string.est_desc6), context.getString(R.string.est_txt6)),
            DataEstatuto(context.getString(R.string.est_cap7), context.getString(R.string.est_desc7), context.getString(R.string.est_txt7)),
            DataEstatuto(context.getString(R.string.est_cap8), context.getString(R.string.est_desc8), context.getString(R.string.est_txt8)),
            DataEstatuto(context.getString(R.string.est_cap9), context.getString(R.string.est_desc9), context.getString(R.string.est_txt9)),
            DataEstatuto(context.getString(R.string.est_cap10), context.getString(R.string.est_desc10), context.getString(R.string.est_txt10)),
        )
    }
}

class EstatutoAdapter(private val artigos: List<DataEstatuto>, private val onClick: (DataEstatuto) -> Unit) :
    RecyclerView.Adapter<EstatutoAdapter.ArtigoViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArtigoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.hino_item, parent, false)
        return ArtigoViewHolder(view)
    }

    override fun onBindViewHolder(holder: ArtigoViewHolder, position: Int) {
        holder.bind(artigos[position], onClick)
    }

    override fun getItemCount(): Int = artigos.size

    class ArtigoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val estatutoCapitulo: TextView = itemView.findViewById(R.id.hino_codigo)
        private val estatutoDescricao: TextView = itemView.findViewById(R.id.hino_nome)

        fun bind(hino: DataEstatuto, onClick: (DataEstatuto) -> Unit) {
            estatutoCapitulo.text = hino.capitulo
            estatutoDescricao.text = hino.descricao
            itemView.setOnClickListener { onClick(hino) }
        }
    }
}

