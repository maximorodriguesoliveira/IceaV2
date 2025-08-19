package com.example.iceav2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

data class Evento(val nome: String, val data: LocalDate)

class Agenda : ComponentActivity() {
    private val eventos = listOf(
        Evento("Reunião Geral com a Liderança", LocalDate.of(2025, 1, 19)),
        Evento("Santa Ceia", LocalDate.of(2025, 2, 2)),
        Evento("Culto de Jovens 'Temático'(Sede) ", LocalDate.of(2025, 2, 15)),
        Evento("Encerramento Companha Oferta Alçada", LocalDate.of(2025, 2, 23)),
        Evento("Santa Ceia", LocalDate.of(2025, 3, 2)),
        Evento("Culto de Aniversário Círculo de Oração (Sede)", LocalDate.of(2025, 3, 30)),
        Evento("Santa Ceia part. Congregação Boa Vista", LocalDate.of(2025, 4, 6)),
        Evento("Reservado para Coordenação do VIII Conai", LocalDate.of(2025, 4, 13)),
        Evento("Início do VIII Conai", LocalDate.of(2025, 4, 18)),
        Evento("VIII Conai", LocalDate.of(2025, 4, 19)),
        Evento("VIII Conai", LocalDate.of(2025, 4, 20)),
        Evento("Encerramento do VIII Conai", LocalDate.of(2025, 4, 21)),
        Evento("Mutirão no Refúgio Maanaim", LocalDate.of(2025, 5, 1)),
        Evento("Mutirão no Refúgio Maanaim", LocalDate.of(2025, 5, 2)),
        Evento("Mutirão no Refúgio Maanaim", LocalDate.of(2025, 5, 3)),
        Evento("Mutirão no Refúgio Maanaim", LocalDate.of(2025, 5, 4)),
        Evento("Santa Ceia part. Congregação Calisto Abrão", LocalDate.of(2025, 5, 4)),
        Evento("Homenagem ao Dia das Mães", LocalDate.of(2025, 5, 11)),
        Evento("Chá de Mulheres (Sede)", LocalDate.of(2025, 5, 17)),
        Evento("Avivamento de Varões Congregação Boa Vista", LocalDate.of(2025, 5, 24)),
        Evento("Avivamento de Varões Congregação Boa Vista", LocalDate.of(2025, 5, 25)),
        Evento("Santa Ceia part. Congregação Jardim das Américas", LocalDate.of(2025, 6, 1)),
        Evento("Homenagem ao Dia dos Pastores", LocalDate.of(2025, 6, 8)),
        Evento("Dia dos Namorados", LocalDate.of(2025, 6, 12)),
        Evento("Pescaria Varões Congregação Boa Vista - Refúgio Maanaim", LocalDate.of(2025, 6, 19)),
        Evento("Pescaria Varões Congregação Boa Vista - Refúgio Maanaim", LocalDate.of(2025, 6, 20)),
        Evento("Pescaria Varões Congregação Boa Vista - Refúgio Maanaim", LocalDate.of(2025, 6, 21)),
        Evento("Pescaria Varões Congregação Boa Vista - Refúgio Maanaim", LocalDate.of(2025, 6, 22)),
        Evento("Celebração 38º Aniversário da ICEA", LocalDate.of(2025, 6, 22)),
        Evento("Avivamento de Varões na Sede", LocalDate.of(2025, 6, 28)),
        Evento("Avivamento de Varões na Sede", LocalDate.of(2025, 6, 29)),
        Evento("Santa Ceia", LocalDate.of(2025, 7, 6)),
        Evento("EBF Escola Bíblica de Férias", LocalDate.of(2025, 7, 12)),
        Evento("Culto na respons. dos Departamentos de Louvor locais", LocalDate.of(2025, 7, 13)),
        Evento("Avivamento de Varões Congregação Calisto Abrão", LocalDate.of(2025, 7, 19)),
        Evento("Avivamento de Varões Congregação Calisto Abrão", LocalDate.of(2025, 7, 20)),
        Evento("Mutirão no Refúgio Maanaim", LocalDate.of(2025, 7, 31)),
        Evento("Mutirão no Refúgio Maanaim", LocalDate.of(2025, 8, 1)),
        Evento("Mutirão no Refúgio Maanaim", LocalDate.of(2025, 8, 2)),
        Evento("Mutirão no Refúgio Maanaim", LocalDate.of(2025, 8, 3)),
        Evento("Santa Ceia", LocalDate.of(2025, 8, 3)),
        Evento("Homenagem ao Dia dos Pais", LocalDate.of(2025, 8, 10)),
        Evento("Avivamento de Senhoras na Sede", LocalDate.of(2025, 8, 23)),
        Evento("Avivamento de Senhoras na Sede", LocalDate.of(2025, 8, 24)),
        Evento("Santa Ceia", LocalDate.of(2025, 9, 7)),
        Evento("Congresso Unificado de Varões e Senhoras em Assunção de Goiás", LocalDate.of(2025, 9, 20)),
        Evento("Congresso Unificado de Varões e Senhoras em Assunção de Goiás", LocalDate.of(2025, 9, 21)),
        Evento("Seminário de Louvor (Sede)", LocalDate.of(2025, 9, 27)),
        Evento("Seminário de Louvor (Sede)", LocalDate.of(2025, 9, 28)),
        Evento("Santa Ceia", LocalDate.of(2025, 10, 5)),
        Evento("Comemoração ao Dia da Criança - EBD", LocalDate.of(2025, 10, 11)),
        Evento("Ensaio Geral dos Jovens para o XIV Conai", LocalDate.of(2025, 10, 18)),
        Evento("Conferência de Homens na Congregação do Jardim das Américas", LocalDate.of(2025, 10, 25)),
        Evento("Conferência de Homens na Congregação do Jardim das Américas", LocalDate.of(2025, 10, 26)),
        Evento("Santa Ceia", LocalDate.of(2025, 11, 2)),
        Evento("XIV Conai Jovem", LocalDate.of(2025, 11, 29)),
        Evento("XIV Conai Jovem", LocalDate.of(2025, 11, 30)),
        Evento("Abertura Campanha da Colheita", LocalDate.of(2025, 12, 3)),
        Evento("Santa Ceia", LocalDate.of(2025, 12, 7)),
        Evento("Encerramento do Departamento de Jovens (Sede)", LocalDate.of(2025, 12, 13)),
        Evento("Reunião Corpo de Obreiros", LocalDate.of(2025, 12, 14)),
        Evento("Cantata de Natal", LocalDate.of(2025, 12, 21)),
        Evento("Inicio do Recesso para o Natal em família", LocalDate.of(2025, 12, 22)),
        Evento("Reinício das Atividades - Culto normal nas igrejas", LocalDate.of(2025, 12, 28)),
        Evento("Confraternização Iceana", LocalDate.of(2025, 12, 31))
    )

    private val feriados = listOf(
        LocalDate.of(2025,1,1),
        LocalDate.of(2025,3,4),
        LocalDate.of(2025,4,18),
        LocalDate.of(2025,4,21),
        LocalDate.of(2025,5,1),
        LocalDate.of(2025,6,19),
        LocalDate.of(2025,7,26),
        LocalDate.of(2025,7,31),
        LocalDate.of(2025,9,7),
        LocalDate.of(2025,10,12),
        LocalDate.of(2025,11,2),
        LocalDate.of(2025,11,15),
        LocalDate.of(2025,11,20),
        LocalDate.of(2025,12,25)
    )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalendarView(eventos, feriados)
        }
    }
}

@Composable
fun CalendarView(eventos: List<Evento>, feriados: List<LocalDate>) {
    var selectedDate by remember { mutableStateOf(LocalDate.now()) }
    var showEventsDialog by remember { mutableStateOf(false) }
    var selectedEvents by remember { mutableStateOf<List<Evento>>(emptyList()) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Agenda", style = MaterialTheme.typography.headlineLarge)

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OutlinedButton(
                onClick = { selectedDate = selectedDate.minusMonths(1) },
                border = BorderStroke(1.dp, Color(0xFF33B5E5))
            ) {
                Text("Anterior")
            }
            AnimatedContent(targetState = selectedDate) { targetDate ->
            Text(
                text = targetDate.format(
                    DateTimeFormatter.ofPattern("MMMM yyyy", Locale("pt", "BR"))
                ).replaceFirstChar { it.uppercase() },
                style = MaterialTheme.typography.titleLarge
            )
        }
            OutlinedButton(
                onClick = { selectedDate = selectedDate.plusMonths(1) },
                border = BorderStroke(1.dp, Color(0xFF33B5E5))
            ) {
                Text("Próximo")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        //Botão para voltar ao mês atual
        OutlinedButton(
            onClick = { selectedDate = LocalDate.now()},
            border = BorderStroke(1.dp, Color(0xFF33B5E5))
        ) {
            Text("Mês Atual")
        }

        Spacer(modifier = Modifier.height(16.dp))

        DaysOfWeekHeader()

        LazyVerticalGrid(
            columns = GridCells.Fixed(7),
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(daysInMonthWithOffset(selectedDate)) { day ->
                if (day != null) {
                    DayItem(
                        day = day,
                        eventos = eventos.filter { it.data == day },
                        isFeriado = feriados.contains(day), // Passando se é feriado
                        isHoje = day == LocalDate.now(),
                        onDayClick = {
                            val eventosDoDia = eventos.filter {it.data == day}
                            if (eventosDoDia.isNotEmpty()) {
                                selectedEvents = eventosDoDia
                                showEventsDialog = true
                            }
                        }
                    )
                } else {
                    Spacer(modifier = Modifier.size(40.dp))
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(text = "Eventos", style = MaterialTheme.typography.titleMedium)
        LazyColumn {
            items(eventos.filter { it.data.month == selectedDate.month && it.data.year == selectedDate.year }) { evento ->
                EventItem(evento)
            }
        }
        //Dialog para mostrar eventos ao clicar no dia
        if (showEventsDialog){
            AlertDialog(
                onDismissRequest = { showEventsDialog = false},
                title = {
                    Text("Eventos em ${selectedEvents.first().data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))}") },
                text = {
                    Column {
                        selectedEvents.forEach { evento ->
                            Text(text = evento.nome, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = { showEventsDialog = false }) {
                        Text("Fechar")
                    }
                }
            )
        }
    }
}

@Composable
fun DaysOfWeekHeader() {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        // Nome dos dias da semana (em português)
        val daysOfWeek = listOf("Dom", "Seg", "Ter", "Qua", "Qui", "Sex", "Sáb")

        daysOfWeek.forEach { day ->
            Text(
                text = day,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold,// Distribui igualmente os dias
                textAlign = TextAlign.Center
            )
        }
    }
}


@Composable
fun DayItem(
    day: LocalDate,
    eventos: List<Evento>,
    isFeriado: Boolean,
    isHoje: Boolean,
    onDayClick: () -> Unit
) {
    val temEvento = eventos.isNotEmpty()

    val corDeFundo = when {
        isFeriado && temEvento -> Color(0xFF71C3F7)
        isFeriado -> Color(0xFF82e0aa)
        isHoje -> Color(0xFF2e8bc0)
        temEvento -> Color(0xFF71C3F7)
        else -> Color.Transparent
    }

    val corTexto = when {
        isFeriado -> Color.Red
        isHoje -> Color.White
        temEvento -> Color.Black
        else -> Color.Black
    }

    Box(
        modifier = Modifier
            .size(40.dp)
            .border(0.1.dp, Color.Black)
            .background(corDeFundo)
            .clickable { onDayClick()},
        contentAlignment = Alignment.Center
    ) {
        Text(text = day.dayOfMonth.toString(), color = corTexto)

        //Exibe o rótulo "Feriado" se o dia for feriado
        if (isFeriado){
            Text(
                text = "Feriado",
                style = MaterialTheme.typography.labelSmall,
                color = Color.Red,
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 1.dp)
            )
        }
    }
}


@Composable
fun EventItem(evento: Evento) {
    Text(
        text = "${evento.data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))} - ${evento.nome}",
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(1.dp).background(Color(0xFFB4DAFC)).fillMaxWidth().padding(8.dp)
    )
}

fun daysInMonthWithOffset(date: LocalDate): List<LocalDate?> {
    val firstDayOfMonth = date.withDayOfMonth(1)
    val startDayOfWeek = firstDayOfMonth.dayOfWeek.value % 7 // Ajuste para domingo como primeiro dia
    val daysInMonth = date.lengthOfMonth()
    val days = mutableListOf<LocalDate?>()

    repeat(startDayOfWeek) { days.add(null) }
    (1..daysInMonth).forEach { days.add(LocalDate.of(date.year, date.month, it)) }
    return days
}