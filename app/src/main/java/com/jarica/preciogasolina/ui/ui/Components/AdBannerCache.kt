package com.jarica.preciogasolina.ui.ui.Components

import android.content.Context
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView

//CACHE DE BANNERS: UN AdView POR UNIDAD, PRECARGADO AL ARRANCAR Y REUTILIZADO ENTRE PANTALLAS.
//ASI LA NAVEGACION NO RELANZA PETICIONES Y EL BANNER APARECE AL INSTANTE.
object AdBannerCache {

    private val adViews = mutableMapOf<String, AdView>()

    //SE LLAMA EN MainActivity.onCreate TRAS MobileAds.initialize; loadAd SE ENCOLA SI EL SDK AUN NO TERMINO
    fun preload(context: Context, units: Map<String, AdSize>) {
        units.forEach { (adUnitId, adSize) -> getOrCreate(context, adUnitId, adSize) }
    }

    fun getOrCreate(context: Context, adUnitId: String, adSize: AdSize): AdView =
        adViews.getOrPut(adUnitId) {
            AdView(context).apply {
                setAdSize(adSize)
                this.adUnitId = adUnitId
                loadAd(AdRequest.Builder().build())
            }
        }

    //LOS AdView RETIENEN LA ACTIVITY: HAY QUE DESTRUIRLOS EN onDestroy PARA NO FUGARLA
    fun destroyAll() {
        adViews.values.forEach { it.destroy() }
        adViews.clear()
    }
}