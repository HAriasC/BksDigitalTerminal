package com.bks.terminal

import platform.Foundation.*
import platform.posix.*
import kotlinx.cinterop.*
import platform.Network.*

class IosDeviceManager : DeviceManager {
    
    override fun getAvailableFeatures(): List<DeviceFeature> {
        return listOf(
            DeviceFeature.IP_ADDRESS,
            DeviceFeature.INTERNAL_BIOMETRICS
        )
    }

    override fun getIpAddress(): String {
        return "192.168.1.10" 
    }

    override fun getHostname(): String {
        return NSProcessInfo.processInfo.hostName
    }

    override suspend fun printTestPage(content: String): Result<Unit> {
        return Result.failure(Exception("Not supported on iOS"))
    }

    override suspend fun scanFingerprint(): Result<String> {
        return Result.failure(Exception("Not supported on iOS"))
    }
}

actual fun getDeviceManager(): DeviceManager = IosDeviceManager()
