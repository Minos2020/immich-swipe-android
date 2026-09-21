package com.minos2020.immichswipe.core.reminder

import android.content.Context
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.minos2020.immichswipe.core.AppLogger
import com.minos2020.immichswipe.core.ReminderInterval
import java.util.concurrent.TimeUnit
import kotlin.random.Random

/**
 * Planifie ou annule le rappel de tri via WorkManager.
 *
 * Le délai avant chaque rappel est tiré au hasard dans la plage de la fréquence choisie.
 * Comme WorkManager ne sait pas varier le délai d'un travail périodique, chaque rappel est
 * un travail unique qui planifie le suivant une fois exécuté (voir [ReminderWorker]).
 * Le travail planifié survit au redémarrage de l'appareil.
 */
class ReminderScheduler(context: Context) {

    private val workManager = WorkManager.getInstance(context.applicationContext)

    /**
     * Planifie le prochain rappel, en remplaçant celui déjà planifié (changement de fréquence).
     */
    fun schedule(interval: ReminderInterval) {
        val delayHours = randomDelayHours(interval)
        val request = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInitialDelay(delayHours, TimeUnit.HOURS)
            .build()
        workManager.enqueueUniqueWork(WORK_NAME, ExistingWorkPolicy.REPLACE, request)
        AppLogger.i("Reminder", "Prochain rappel (${interval.name}) dans ${delayHours / 24} j ${delayHours % 24} h")
    }

    fun cancel() {
        workManager.cancelUniqueWork(WORK_NAME)
        AppLogger.i("Reminder", "Rappel annulé")
    }

    companion object {
        const val WORK_NAME = "cleanup_reminder"

        /**
         * Tire un délai en heures entre minDays et maxDays (bornes incluses).
         */
        fun randomDelayHours(interval: ReminderInterval, random: Random = Random.Default): Long {
            return random.nextLong(interval.minDays * 24, interval.maxDays * 24 + 1)
        }
    }
}
