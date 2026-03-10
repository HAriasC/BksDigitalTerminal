package com.bks.terminal

class WasmDeviceManager : DeviceManager {
    override fun getAvailableFeatures(): List<DeviceFeature> {
        return listOf(DeviceFeature.IP_ADDRESS)
    }

    override fun getIpAddress(): String {
        return "Wasm Client"
    }

    override fun getHostname(): String {
        return "WebAssembly Host"
    }

    override suspend fun printTestPage(content: String): Result<Unit> {
        return Result.failure(Exception("Not supported in Wasm"))
    }

    override suspend fun scanFingerprint(): Result<String> {
        return Result.failure(Exception("Not supported in Wasm"))
    }
}

actual fun getDeviceManager(): DeviceManager = WasmDeviceManager()
