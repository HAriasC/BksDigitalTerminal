# BKS - Terminal Digital de Autoservicio (PoC Multiplataforma)

Este proyecto es una Prueba de Concepto (PoC) desarrollada en **Kotlin Multiplatform** y **Compose Multiplatform** para demostrar la viabilidad de acceder a recursos de hardware (IP, Impresoras Térmicas Industriales, Lectores Biométricos) desde una base de código compartida para el sector financiero.

## 🚀 Distribución y Release (Desktop/ATM/Quiosco)

Para entornos industriales, el proyecto está configurado para generar instaladores nativos que incluyen su propio JRE (Java Runtime Environment), garantizando la compatibilidad sin dependencias externas en el equipo destino.

### Comandos de Empaquetado

Ejecuta estos comandos desde la terminal para generar los instaladores según el Sistema Operativo:

| Plataforma Destino | Comando de Gradle | Formato Resultante |
| :--- | :--- | :--- |
| **Windows (Industrial)** | `./gradlew :composeApp:packageMsi` | `.msi` (Instalador Profesional) |
| **Linux (Kiosco)** | `./gradlew :composeApp:packageDeb` | `.deb` (Debian/Ubuntu) |
| **macOS** | `./gradlew :composeApp:packageDmg` | `.dmg` (Imagen de disco) |

> **Nota:** Para generar un instalador `.msi`, debes ejecutar el comando en una máquina con Windows.

### Ubicación de los Instaladores
Los binarios generados se encuentran en:
`composeApp/build/compose/binaries/main/[formato]/`

### Automatización de Pipeline (CI/CD)
El proyecto facilita la integración continua:
1.  **Versicionamiento**: Gestionado en `composeApp/build.gradle.kts` vía `packageVersion`.
2.  **Actualizaciones**: Uso de `upgradeUuid` para asegurar actualizaciones limpias en terminales ya desplegadas.
3.  **Instalación Silenciosa**: Compatible con despliegues remotos masivos:
    ```shell
    msiexec /i BKS_ATM_Demo-1.0.0.msi /quiet /qn
    ```

---

## 🛠 Arquitectura de Hardware

*   **[:shared](./shared/src)**: Centraliza la lógica de detección de periféricos.
    *   `jvmMain`: Simulación de hardware real (VID/PID de impresoras Custom y lectores DigitalPersona).
    *   `androidMain`: Detección activa vía `UsbManager` (soporte OTG).
    *   `iosMain/jsMain`: Gestión de capacidades según las restricciones del Sandbox.
*   **[:composeApp](./composeApp/src)**: Interfaz de usuario dinámica que adapta el menú de opciones en tiempo real basándose en el hardware detectado.

---
© 2026 BKS Solutions Perú - Confidencial PoC.
