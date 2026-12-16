package cz.utb.meteodenik.ui.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import cz.utb.meteodenik.R
import cz.utb.meteodenik.ui.VyberObrazkuProMesto
import cz.utb.meteodenik.ui.mesta.ObrazekMestaViewModel

@Composable
fun DetailObrazovka(
    onZpet: () -> Unit,
    viewModel: DetailViewModel = viewModel()
) {
    val stav by viewModel.uiState.collectAsStateWithLifecycle()

    // Pro první pokus použijeme ID města 1.
    val mestoId = 1

    val obrazekVm: ObrazekMestaViewModel = hiltViewModel()

    val adresa by remember(mestoId) {
        obrazekVm.adresa(mestoId)
    }.collectAsStateWithLifecycle(initialValue = null)

    Scaffold { insety ->
        Column(
            modifier = Modifier
                .padding(insety)
                .padding(16.dp)
        ) {
            Text(
                text = stav.mesto?.nazev
                    ?: stringResource(R.string.mesto_nezname),
                style = MaterialTheme.typography.headlineMedium
            )

            VyberObrazkuProMesto(
                ulozenaAdresa = adresa,
                onVybrano = { uri ->
                    obrazekVm.uloz(mestoId, uri.toString())
                }
            )

            Button(
                onClick = onZpet,
                modifier = Modifier.padding(top = 24.dp)
            ) {
                Text(stringResource(R.string.zpet))
            }
        }
    }
}
