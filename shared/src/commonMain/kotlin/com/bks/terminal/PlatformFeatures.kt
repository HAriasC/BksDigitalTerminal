package com.bks.terminal

enum class DeviceFeature(val displayName: String) {
    IP_ADDRESS("Obtener IP/Hostname"),
    USB_PRINTER("Impresora Térmica Industrial"),
    BT_PRINTER("Impresora (Bluetooth)"),
    FINGERPRINT_SCANNER("Lector Biométrico DigitalPersona"),
    INTERNAL_BIOMETRICS("Biometría Interna (FaceID/TouchID)")
}

interface DeviceManager {
    fun getAvailableFeatures(): List<DeviceFeature>
    fun getIpAddress(): String
    fun getHostname(): String
    suspend fun printTestPage(content: String): Result<Unit>
    suspend fun scanFingerprint(): Result<String>
}

expect fun getDeviceManager(): DeviceManager
