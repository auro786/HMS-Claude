package com.hindumantras.sangrah

import java.util.Calendar

/** Picks one mantra per calendar day, cycling through the whole collection. */
object DailyMantra {

    fun today(): Mantra? {
        val all = MantraDatabase.mantras
        if (all.isEmpty()) return null
        val cal = Calendar.getInstance()
        val seed = cal.get(Calendar.YEAR) * 400 + cal.get(Calendar.DAY_OF_YEAR)
        return all[seed % all.size]
    }
}
