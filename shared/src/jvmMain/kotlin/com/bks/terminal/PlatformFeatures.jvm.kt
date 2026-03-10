package com.bks.terminal

import java.net.InetAddress
import java.net.NetworkInterface

class JvmDeviceManager : DeviceManager {
    override fun getAvailableFeatures(): List<DeviceFeature> {
        return listOf(
            DeviceFeature.IP_ADDRESS,
            DeviceFeature.USB_PRINTER,
            DeviceFeature.FINGERPRINT_SCANNER
        )
    }

    override fun getIpAddress(): String {
        return try {
            val interfaces = NetworkInterface.getNetworkInterfaces()
            var bestAddr: String? = null
            
            while (interfaces.hasMoreElements()) {
                val iface = interfaces.nextElement()
                if (iface.isLoopback || !iface.isUp) continue
                
                val addrs = iface.inetAddresses
                while (addrs.hasMoreElements()) {
                    val addr = addrs.nextElement()
                    if (addr is java.net.Inet4Address) {
                        // Preferimos la primera IP IPv4 que no sea loopback
                        return addr.hostAddress
                    }
                }
            }
            bestAddr ?: "127.0.0.1"
        } catch (e: Exception) {
            "127.0.0.1"
        }
    }

    override fun getHostname(): String {
        return try {
            InetAddress.getLocalHost().hostName
        } catch (e: Exception) {
            "Bks-Terminal-Industrial"
        }
    }

    override suspend fun printTestPage(content: String): Result<Unit> {
        return Result.success(Unit)
    }

    override suspend fun scanFingerprint(): Result<String> {
        return Result.success("BIO_SUCCESS_SAMPLE")
    }
}

actual fun getDeviceManager(): DeviceManager = JvmDeviceManager()
