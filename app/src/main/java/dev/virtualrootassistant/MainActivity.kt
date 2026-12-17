package dev.virtualrootassistant

import android.app.Activity
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import java.io.File

class MainActivity : Activity() {
    private lateinit var report: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 48, 36, 24)
        }
        val title = TextView(this).apply {
            text = "Virtual Root Assistant"
            textSize = 25f
        }
        report = TextView(this).apply {
            textSize = 16f
            setPadding(0, 28, 0, 24)
        }
        val check = Button(this).apply {
            text = "ПРОВЕРИТЬ ROOT И СИСТЕМУ"
            setOnClickListener { report.text = buildReport() }
        }
        val rootButton = Button(this).apply {
            text = "ПОЛУЧИТЬ ROOT"
            setOnClickListener {
                report.text = "Обычное APK не может самостоятельно повысить свои права. " +
                    "Нужен поддерживаемый Virtual Master способ изменения системного образа. " +
                    "Эта версия выполняет диагностику и не обходит изоляцию виртуальной среды."
            }
        }
        layout.addView(title)
        layout.addView(report)
        layout.addView(check)
        layout.addView(rootButton)
        setContentView(layout)
        report.text = buildReport()
    }

    private fun buildReport(): String {
        val abis = Build.SUPPORTED_ABIS.joinToString()
        val suFound = listOf("/system/bin/su", "/system/xbin/su", "/sbin/su")
            .any { File(it).exists() }
        val bootState = try {
            val p = Runtime.getRuntime().exec(arrayOf("/system/bin/getprop", "ro.boot.verifiedbootstate"))
            p.inputStream.bufferedReader().use { it.readText().trim() }.ifBlank { "неизвестно" }
        } catch (_: Exception) { "не удалось прочитать" }

        return listOf(
            "Android: ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})",
            "Устройство: ${Build.MANUFACTURER} ${Build.MODEL}",
            "Архитектура: $abis",
            "Файл su найден: ${if (suFound) "да" else "нет"}",
            "Verified Boot state: $bootState",
            "",
            "Отсутствие файла su не доказывает отсутствие Root.",
            "Статус Bootloader нельзя надёжно определить одинаково на всех виртуальных платформах."
        ).joinToString("\n")
    }
}
