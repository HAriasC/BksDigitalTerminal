package com.bks.terminal

import kotlinx.browser.window

class JsDeviceManager : DeviceManager {
    override fun getAvailableFeatures(): List<DeviceFeature> {
        // En Web, solo podemos simular o usar APIs muy limitadas
        return listOf(DeviceFeature.IP_ADDRESS)
    }

    override fun getIpAddress(): String {
        return "Browser Client"
    }

    override fun getHostname(): String {
        return window.location.hostname
    }

    override suspend fun printTestPage(content: String): Result<Unit> {
        return Result.failure(Exception("Impresión USB no soportada en Web genérica"))
    }

    override suspend fun scanFingerprint(): Result<String> {
        return Result.failure(Exception("Lector serial no soportado en Web"))
    }
}

actual fun getDeviceManager(): DeviceManager = JsDeviceManager()
