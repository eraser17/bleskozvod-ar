package com.bleskozvod.ar

/**
 * Triedy ochrany bleskozvodu podľa STN EN 62305-1 (IEC 62305)
 * a im zodpovedajúce polomery valivej gule.
 *
 * LPS I   -> 20 m  (najprísnejšia ochrana, napr. výbušniny, jadrové zariadenia)
 * LPS II  -> 30 m
 * LPS III -> 45 m  (bežné rodinné domy)
 * LPS IV  -> 60 m  (najmenej prísna ochrana)
 */
enum class LpsClass(val label: String, val radiusMeters: Float) {
    I("LPS I", 20f),
    II("LPS II", 30f),
    III("LPS III", 45f),
    IV("LPS IV", 60f);

    companion object {
        fun next(current: LpsClass): LpsClass {
            val values = entries.toTypedArray()
            val idx = values.indexOf(current)
            return values[(idx + 1) % values.size]
        }
    }
}

/**
 * MVP fáza 1: guľa sa iba vizuálne umiestni v reálnej mierke na ťuknutý bod.
 * Používateľ ju vizuálne porovná s hranou strechy / hrotom bleskozvodu.
 *
 * Fáza 2 (budúca práca): tu pribudne funkcia napr.
 *   fun isPointProtected(point: Vector3, protectionPoints: List<Vector3>, radius: Float): Boolean
 * ktorá pre daný bod strechy overí, či existuje pozícia gule s daným polomerom,
 * ktorá sa dotýka aspoň dvoch bodov ochrannej sústavy bez toho, aby pretla iný bod strechy.
 * Toto si vyžaduje 3D mesh strechy (napr. z ARCore Depth API) a je zámerne mimo MVP.
 */
