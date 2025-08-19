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

class RegimentoMenu : ComponentActivity() {
    private lateinit var adapter: RegimentoAdapter
    private lateinit var artigos: List<DataRegimento> // Lista completa de hinos
    private lateinit var artigosFiltrados: MutableList<DataRegimento> // Lista filtrada

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.regimento_menu)

        val searchView: androidx.appcompat.widget.SearchView = findViewById(R.id.search_view_reg)
        searchView.queryHint = "Pesquise pelo trecho do Regimento"
        searchView.setIconifiedByDefault(false) // Expande o SearchView ao iniciar
        searchView.isFocusable = false // Evita abrir o teclado imediatamente
        searchView.clearFocus() // Remove o foco inicial do SearchView

        val recyclerView: RecyclerView = findViewById(R.id.recycler_view_reg)

        // Inicializa a lista de hinos
        artigos = ArtigosMenuScreen(this)
        artigosFiltrados = artigos.toMutableList()

        // Configura o Adapter
        adapter = RegimentoAdapter(artigosFiltrados) { artigoSelecionado ->
            val intent = Intent(this, Regimento::class.java).apply {
                putExtra("REGIMENTO_CAPITULO", artigoSelecionado.capitulo)
                putExtra("REGIMENTO_DESCRICAO", artigoSelecionado.descricao)
                putExtra("REGIMENTO_TEXTO", artigoSelecionado.texto)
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

    // Método que filtra os hinos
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
    private fun ArtigosMenuScreen(context: Context): List<DataRegimento> {
        return listOf(
            DataRegimento(context.getString(R.string.reg_cap1), context.getString(R.string.reg_desc1), context.getString(R.string.reg_txt1)),
            DataRegimento(context.getString(R.string.reg_cap2), context.getString(R.string.reg_desc2), context.getString(R.string.reg_txt2)),
            DataRegimento(context.getString(R.string.reg_cap3), context.getString(R.string.reg_desc3), context.getString(R.string.reg_txt3)),
            DataRegimento(context.getString(R.string.reg_cap4), context.getString(R.string.reg_desc4), context.getString(R.string.reg_txt4)),
            DataRegimento(context.getString(R.string.reg_cap5), context.getString(R.string.reg_desc5), context.getString(R.string.reg_txt5)),
            DataRegimento(context.getString(R.string.reg_cap6), context.getString(R.string.reg_desc6), context.getString(R.string.reg_txt6)),
            DataRegimento(context.getString(R.string.reg_cap7), context.getString(R.string.reg_desc7), context.getString(R.string.reg_txt7)),
            DataRegimento(context.getString(R.string.reg_cap8), context.getString(R.string.reg_desc8), context.getString(R.string.reg_txt8)),
        )
    }
}

class RegimentoAdapter(private val artigos: List<DataRegimento>, private val onClick: (DataRegimento) -> Unit) :
    RecyclerView.Adapter<RegimentoAdapter.ArtigoViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArtigoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.hino_item, parent, false)
        return ArtigoViewHolder(view)
    }

    override fun onBindViewHolder(holder: ArtigoViewHolder, position: Int) {
        holder.bind(artigos[position], onClick)
    }

    override fun getItemCount(): Int = artigos.size

    class ArtigoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val regimentoCapitulo: TextView = itemView.findViewById(R.id.hino_codigo)
        private val regimentoDescricao: TextView = itemView.findViewById(R.id.hino_nome)

        fun bind(hino: DataRegimento, onClick: (DataRegimento) -> Unit) {
            regimentoCapitulo.text = hino.capitulo
            regimentoDescricao.text = hino.descricao
            itemView.setOnClickListener { onClick(hino) }
        }
    }
}