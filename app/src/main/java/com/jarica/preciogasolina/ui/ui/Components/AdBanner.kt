package com.jarica.preciogasolina.ui.ui.Components

import android.view.ViewGroup
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.gms.ads.AdSize

//BANNER ADMOB COMPARTIDO: CADA PANTALLA PASA SU adUnitId Y TAMAÑO.
//LA VISTA SALE DE AdBannerCache (PRECARGADA EN MainActivity), POR ESO AQUI NO SE CARGA NI SE DESTRUYE.
@Composable
fun AdBanner(
    adUnitId: String,
    adSize: AdSize = AdSize.BANNER,
    modifier: Modifier = Modifier
) {
    AndroidView(
        modifier = modifier.fillMaxWidth(),
        factory = { context ->
            AdBannerCache.getOrCreate(context, adUnitId, adSize).also { adView ->
                //LA MISMA VISTA VIAJA ENTRE PANTALLAS: HAY QUE SOLTARLA DEL PADRE ANTERIOR ANTES DE ACOPLARLA
                (adView.parent as? ViewGroup)?.removeView(adView)
            }
        },
        onRelease = { adView ->
            (adView.parent as? ViewGroup)?.removeView(adView)
        }
    )
}
