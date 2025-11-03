@file:OptIn(ExperimentalMaterial3Api::class)

package com.luiz.od2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.luiz.od2.controller.CharacterController
import com.luiz.od2.data.db.CharacterEntity
import com.luiz.od2.model.Personagem
import com.luiz.od2.model.atributos.DistribuicaoTipo
import com.luiz.od2.viewmodel.CharacterViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun Od2App() {
    MaterialTheme {
        Surface(Modifier.fillMaxSize()) {
            TelaCriacaoPersonagem()
        }
    }
}

@Composable
fun TelaCriacaoPersonagem(
    controller: CharacterController = remember { CharacterController() }
) {
    val context = LocalContext.current
    val vm: CharacterViewModel = viewModel(factory = CharacterViewModel.provideFactory(context))
    var nome by remember { mutableStateOf("") }
    var nivel by remember { mutableStateOf(1) }

    val racas = listOf("Humano", "Elfo", "Anão", "Orc")
    val classes = listOf("Guerreiro", "Ladrão", "Mago")

    var racaEscolhida by remember { mutableStateOf(racas.first()) }
    var classeEscolhida by remember { mutableStateOf(classes.first()) }
    var dist by remember { mutableStateOf(DistribuicaoTipo.CLASSICO) }
    var personagem by remember { mutableStateOf<Personagem?>(null) }

    // Observa a lista de personagens salvos (StateFlow exposto pelo ViewModel)
    val salvos by vm.characters.collectAsState()


    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Criação de Personagem - Old Dragon 2",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        OutlinedTextField(
            value = nome,
            onValueChange = { nome = it },
            label = { Text("Nome do Personagem") },
            modifier = Modifier.fillMaxWidth()
        )

        // Nível (faixa 1..10)
        NivelSelector(nivel = nivel, onNivelChange = { nivel = it })

        // Dropdowns
        ComboBoxStable("Raça", racas, racaEscolhida) { racaEscolhida = it }
        ComboBoxStable("Classe", classes, classeEscolhida) { classeEscolhida = it }

        Text("Distribuição de Atributos:")
        SegmentedDistribuicao(dist) { dist = it }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = {
                val p = controller.gerarPersonagem(
                    nome, racaEscolhida, classeEscolhida, nivel, dist
                )
                personagem = p
                vm.saveFrom(p) // ← AUTO-SALVA AQUI
            }) {
                Text("Gerar Personagem")
            }
        }


        Divider()

        personagem?.let { ResultadoPersonagem(it) }

        Spacer(Modifier.height(16.dp))

        Text(
            "Personagens Salvos",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )

        SavedList(
            items = salvos,       // ← agora é o estado coletado
            onDelete = { vm.deleteById(it) }
        )

    }
}

@Composable
fun ComboBoxStable(
    label: String,
    itens: List<String>,
    selecionado: String,
    onChange: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selecionado,
            onValueChange = { /* readOnly */ },
            readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            itens.forEach { item ->
                DropdownMenuItem(
                    text = { Text(item) },
                    onClick = {
                        onChange(item)
                        expanded = false
                    },
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                )
            }
        }
    }
}

@Composable
private fun SegmentedDistribuicao(
    selected: DistribuicaoTipo,
    onChange: (DistribuicaoTipo) -> Unit
) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        FilterChip(
            selected = selected == DistribuicaoTipo.CLASSICO,
            onClick = { onChange(DistribuicaoTipo.CLASSICO) },
            label = { Text("Clássico") }
        )
        FilterChip(
            selected = selected == DistribuicaoTipo.AVENTUREIRO,
            onClick = { onChange(DistribuicaoTipo.AVENTUREIRO) },
            label = { Text("Aventureiro") }
        )
        FilterChip(
            selected = selected == DistribuicaoTipo.HEROICO,
            onClick = { onChange(DistribuicaoTipo.HEROICO) },
            label = { Text("Heróico") }
        )
    }
}

@Composable
private fun ResultadoPersonagem(p: Personagem) {
    val ataque = p.calcularAtaque()
    val defesa = p.calcularDefesa()
    val racaNome = p.raca.nome
    val classeNome = p.classe.nome
    val habilidade = p.classe.habilidadeEspecial()
        .substringBefore("contentReference")
        .trim()

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Personagem", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text("Nome: ${p.nome}")
            Text("Raça: $racaNome")
            Text("Classe: $classeNome (Nível ${p.classe.nivel})")

            Divider()

            Text("Atributos", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(
                "FOR=${p.atributos.forca}, DES=${p.atributos.destreza}, CON=${p.atributos.constituicao}, " +
                        "INT=${p.atributos.inteligencia}, SAB=${p.atributos.sabedoria}, CAR=${p.atributos.carisma}"
            )

            Divider()

            Text("Combate", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text("Ataque: $ataque   •   CA: $defesa")

            Divider()

            Text("Habilidade Especial", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(habilidade)
        }
    }
}

@Composable
private fun SavedList(
    items: List<CharacterEntity>,
    onDelete: (Long) -> Unit
) {
    if (items.isEmpty()) {
        Text("Nenhum personagem salvo ainda.")
        return
    }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items.forEach { ch ->
            Card {
                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("${ch.nome} • ${ch.raca} • ${ch.classe} (Nv ${ch.nivel})")
                        IconButton(onClick = { onDelete(ch.id) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Excluir")
                        }
                    }
                    Text("FOR ${ch.forca}, DES ${ch.destreza}, CON ${ch.constituicao}, INT ${ch.inteligencia}, SAB ${ch.sabedoria}, CAR ${ch.carisma}")
                }
            }
        }
    }
}


@Composable
private fun NivelSelector(
    nivel: Int,
    onNivelChange: (Int) -> Unit,
    min: Int = 1,
    max: Int = 10
) {
    var temp by remember { mutableStateOf(nivel.toFloat()) }

    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Text("Nível: $nivel")
        Spacer(Modifier.width(8.dp))
        Slider(
            value = temp,
            valueRange = min.toFloat()..max.toFloat(),
            steps = (max - min - 1).coerceAtLeast(0),
            onValueChange = { temp = it },
            onValueChangeFinished = { onNivelChange(temp.toInt().coerceIn(min, max)) },
            modifier = Modifier.weight(1f)
        )
    }
}
