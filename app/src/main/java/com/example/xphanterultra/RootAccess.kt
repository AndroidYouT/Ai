package com.example.xphanterultra

object RootAccess {
    // Only executes fixed, app-defined commands. Never pass arbitrary text from UI into su.
    fun run(command: String): String = try {
        val allowed = setOf("id", "cat /sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq")
        if (command !in allowed) return "Command not allowed"
        val p = Runtime.getRuntime().exec(arrayOf("su", "-c", command))
        val output = p.inputStream.bufferedReader().use { it.readText() }
        p.waitFor()
        output
    } catch (_: Exception) { "" }
}