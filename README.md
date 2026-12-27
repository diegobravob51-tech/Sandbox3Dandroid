# Sandbox 3D para Android

Este proyecto envuelve el archivo HTML original del juego en una aplicación Android nativa con WebView.

## Crear el APK desde GitHub (también puedes iniciar el proceso desde el teléfono)

1. Crea un repositorio nuevo en GitHub.
2. Sube el contenido de esta carpeta al repositorio (los archivos y carpetas de dentro, incluido `.github`).
3. Abre la pestaña **Actions**, selecciona **Build Sandbox 3D APK** y pulsa **Run workflow**. También se ejecuta al subir cambios a `main`.
4. Cuando termine, abre la ejecución y descarga el artefacto **Sandbox3D-APK**.
5. Descomprime el artefacto y encontrarás `app-debug.apk`. Ábrelo en Android para instalarlo.

## Alternativa: crear el APK con Android Studio

1. Instala Android Studio en una computadora.
2. Abre la carpeta `Sandbox3DAndroid` (no el ZIP) con **Open**.
3. Espera a que termine la sincronización de Gradle y acepta instalar el SDK Android 35 si lo solicita.
4. En el menú **Build**, elige **Build Bundle(s) / APK(s) → Build APK(s)**.
5. Al terminar, pulsa **locate** en la notificación. El APK estará en `app/build/outputs/apk/debug/app-debug.apk`.
6. Pasa ese APK al teléfono Android y ábrelo para instalarlo. Si Android lo solicita, permite instalar aplicaciones desde esa fuente.

## Detalles

- Nombre: Sandbox 3D
- Orientación: horizontal
- Pantalla inmersiva: oculta las barras del sistema
- Motor: WebView con aceleración por hardware y JavaScript
- Juego incluido localmente: no necesita conexión para cargar el HTML
- El HTML original está en `app/src/main/assets/index.html`

El APK de depuración se genera mediante GitHub Actions o Android Studio. Este entorno no dispone del SDK/Gradle de Android para compilar el APK directamente aquí.
