package cz.utb.meteodenik.ui.mesta

import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.utb.meteodenik.BuildConfig
import cz.utb.meteodenik.data.MestaKontrakt
import cz.utb.meteodenik.data.MestaProviderKlient
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class ProviderTestViewModel @Inject constructor(
    private val klient: MestaProviderKlient
) : ViewModel() {

    fun otestuj(uri: Uri = MestaKontrakt.URI_MESTA) {
        viewModelScope.launch {
            if (BuildConfig.DEBUG) {
                Log.d("Provider", "Typ: ${klient.typ(uri)}")
                Log.d("Provider", "Seznam přes resolver: ${klient.precti(uri)}")
            }
        }
    }
}