package com.make_new_timerpro_45ultra.quicktimer.service

import android.app.*
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import androidx.core.app.NotificationCompat
import com.make_new_timerpro_45ultra.quicktimer.MainActivity
import com.make_new_timerpro_45ultra.quicktimer.R
import com.make_new_timerpro_45ultra.quicktimer.data.TimerDatabase
import com.make_new_timerpro_45ultra.quicktimer.data.TimerItem
import kotlinx.coroutines.*

class TimerService : Service() {

    private val serviceScope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    private var timerJob: Job? = null
    private val handler = Handler(Looper.getMainLooper())
    private val NOTIFICATION_ID = 1
    private val CHANNEL_ID = "TimerChannel"

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startTimerLoop()
        startForeground(NOTIFICATION_ID, createNotification("Timers are running"))
        return START_STICKY
    }

    private fun startTimerLoop() {
        timerJob?.cancel()
        timerJob = serviceScope.launch {
            while (isActive) {
                val db = TimerDatabase.getDatabase(applicationContext)
                val runningTimers = db.timerDao().getAllRunningTimers()
                
                if (runningTimers.isEmpty()) {
                    stopSelf()
                    break
                }

                for (timer in runningTimers) {
                    val newRemaining = timer.remainingTime - 1000
                    if (newRemaining <= 0) {
                        db.timerDao().updateTimer(timer.copy(
                            remainingTime = newRemaining, // Allow negative for overtime
                            isRunning = true, // Keep it "running" for overtime
                            isCompleted = true,
                            status = "Completed",
                            endTime = if (timer.endTime == 0L) System.currentTimeMillis() else timer.endTime
                        ))
                        if (newRemaining == 0L) {
                            playAlert()
                        }
                    } else {
                        db.timerDao().updateTimer(timer.copy(remainingTime = newRemaining))
                    }
                }
                delay(1000)
            }
        }
    }

    private fun playAlert() {
        val prefs = getSharedPreferences("QuickTimerPrefs", Context.MODE_PRIVATE)
        val soundEnabled = prefs.getBoolean("timer_sound", true)
        val vibrationEnabled = prefs.getBoolean("timer_vibration", true)

        if (soundEnabled) {
            val notification = android.media.RingtoneManager.getDefaultUri(android.media.RingtoneManager.TYPE_NOTIFICATION)
            val r = android.media.RingtoneManager.getRingtone(applicationContext, notification)
            r.play()
        }

        if (vibrationEnabled) {
            val vibrator = getSystemService(Context.VIBRATOR_SERVICE) as android.os.Vibrator
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(android.os.VibrationEffect.createOneShot(500, android.os.VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                vibrator.vibrate(500)
            }
        }
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Timer Service Channel",
                NotificationManager.IMPORTANCE_LOW
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }

    private fun createNotification(content: String): Notification {
        val notificationIntent = Intent(this, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            this, 0, notificationIntent,
            PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("QuickTimer")
            .setContentText(content)
            .setSmallIcon(R.drawable.ic_timer)
            .setContentIntent(pendingIntent)
            .build()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        super.onDestroy()
        timerJob?.cancel()
        serviceScope.cancel()
    }
}
