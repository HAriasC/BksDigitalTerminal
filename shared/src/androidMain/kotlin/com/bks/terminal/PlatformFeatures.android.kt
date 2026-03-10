package com.bks.terminal

import android.content.Context
import android.hardware.usb.UsbManager
import java.net.InetAddress
import java.net.NetworkInterface
import java.util.Collections

class AndroidDeviceManager(private val context: Context) : DeviceManager {
    
    override fun getAvailableFeatures(): List<DeviceFeature> {
        val features = mutableListOf(DeviceFeature.IP_ADDRESS, DeviceFeature.INTERNAL_BIOMETRICS)
        
        val usbManager = context.getSystemService(Context.USB_SERVICE) as UsbManager
        val deviceList = usbManager.deviceList
        
        if (deviceList.isNotEmpty()) {
            features.add(DeviceFeature.USB_PRINTER)
        }
        
        return features
    }

    override fun getIpAddress(): String {
        return try {
            val interfaces = Collections.list(NetworkInterface.getNetworkInterfaces())
            for (intf in interfaces) {
                val addrs = Collections.list(intf.inetAddresses)
                for (addr in addrs) {
                    if (!addr.isLoopbackAddress) {
                        val sAddr = addr.hostAddress ?: ""
                        val isIPv4 = sAddr.indexOf(':') < 0
                        if (isIPv4) return sAddr
                    }
                }
            }
            "127.0.0.1"
        } catch (ex: Exception) { "" }
    }

    override fun getHostname(): String {
        return android.os.Build.MODEL ?: "Android Terminal"
    }

    override suspend fun printTestPage(content: String): Result<Unit> {
        return Result.success(Unit)
    }

    override suspend fun scanFingerprint(): Result<String> {
        return Result.failure(Exception("Lector serial no soportado en Android"))
    }
}

private var _appContext: Context? = null
var appContext: Context
    get() = _appContext ?: throw IllegalStateException("Context not initialized")
    set(value) { _appContext = value }

actual fun getDeviceManager(): DeviceManager = AndroidDeviceManager(appContext)
