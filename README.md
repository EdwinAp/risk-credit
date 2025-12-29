# 🚀 Ordenaris Risk Engine - Guía de Ejecución

Este proyecto es un motor de evaluación de riesgo crediticio desarrollado en **Java 21** con **Spring Boot** y **Redis**. A continuación, se detallan los pasos necesarios para preparar el entorno y ejecutar la aplicación.

---

## 🛠️ Pre-requisitos de Ejecución

Antes de intentar ejecutar la aplicación, asegúrate de contar con las siguientes herramientas instaladas y configuradas:

### 1. Docker & Docker Compose
Es necesario tener instalado **Docker Desktop** (Windows/Mac) o **Docker Engine** (Linux).
* El servicio debe estar en ejecución antes de lanzar el script.
* Verifica la instalación con: `docker --version` y `docker compose version`.

### 2. Entorno de Ejecución Bash
El despliegue está automatizado mediante un archivo `.sh`, por lo que necesitarás una terminal capaz de procesar scripts de Bash:
* **Windows:** Utiliza **Git Bash** (incluido con Git for Windows) o **WSL2**.
* **Linux/Mac:** La terminal nativa funciona correctamente.

### 3. Apache Maven
Debes tener **Maven** instalado y asociado a las **variables de entorno** del sistema (`PATH`).
* Verifica la instalación con: `mvn -version`.

---

## 🚀 Cómo ejecutar la aplicación

Para simplificar el despliegue, utiliza el script `run.sh` ubicado en la raíz:

1.  **Abrir la terminal** en la carpeta del proyecto.
2.  **Otorgar permisos** (solo necesario la primera vez):
    ```bash
    chmod +x run.sh
    ```
3.  **Ejecutar el script:**
    ```bash
    ./run.sh
    ```

**¿Qué hace este script?** Compila el código con Maven, construye la imagen Docker de la aplicación, levanta el contenedor de Redis y muestra los logs en tiempo real.

---

## 🧪 Pruebas y Casos de Uso (Postman / CURL)

Para validar el funcionamiento del motor de riesgo, se adjunta un archivo llamado `risk_cases.sh` que contiene diversas solicitudes **CURL** preparadas para probar distintos escenarios de evaluación.

### Cómo importar en Postman:
No es necesario configurar cada petición manualmente. Puedes importar los comandos CURL directamente:

1.  Abre el archivo `risk_cases.sh` y **copia el comando CURL** completo que desees probar.
2.  En **Postman**, haz clic en el botón **Import** (esquina superior izquierda).
3.  **Pega el código CURL** directamente en el cuadro de texto o en la zona de la URL.
4.  Postman reconocerá automáticamente el método (POST/GET), los encabezados y el cuerpo JSON de la petición.
5.  Haz clic en **Send**.



---

> **Nota:** Para detener los servicios, presiona `Ctrl + C` en la terminal de logs y luego ejecuta `docker compose down`.