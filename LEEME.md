# Bee Lectura — app Android

App para que niños con dislexia lean mejor: haces una foto a un texto, el móvil o la tablet lo lee (sin internet, con Google ML Kit) y lo muestra en sílabas alternando rojo y azul. Perfiles de lector, textos guardados por lector, castellano y catalán.

## Conseguir el APK sin instalar nada (GitHub)

1. Entra en github.com (crea una cuenta si no tienes) → **New repository** → nombre `bee-lectura`, **Public** → Create.
2. En el repositorio vacío: **uploading an existing file** → arrastra **todo el contenido** de esta carpeta (incluida la carpeta `.github`; si tu explorador la oculta, activa "mostrar archivos ocultos") → **Commit changes**.
   - Alternativa con git: `git init && git add . && git commit -m "Bee" && git branch -M main && git remote add origin https://github.com/TU_USUARIO/bee-lectura.git && git push -u origin main`
3. Ve a la pestaña **Actions**. Se pone en marcha "Compilar APK" (unos 5–8 minutos). Si pide permiso para activar Actions, acéptalo.
4. Cuando termine en verde, el APK queda siempre en este enlace fijo:

   `https://github.com/TU_USUARIO/bee-lectura/releases/download/ultima/bee-lectura.apk`

   Ese es el enlace (o el QR) que puedes pasar a tus compañeros.

Cada vez que cambies algo y lo subas, se compila solo y el enlace da la versión nueva. Se puede instalar encima de la anterior sin perder los lectores ni los textos.

## Instalar en la tablet o el móvil

1. Abre el enlace en el dispositivo y descarga `bee-lectura.apk`.
2. Ábrelo. Android avisará de que es una app de fuera de Play Store: pulsa **Ajustes → Permitir de esta fuente** y vuelve atrás → **Instalar**.
3. Si aparece Play Protect, pulsa **Más detalles → Instalar de todos modos** (sale porque la app no está en Play Store).
4. La primera vez que pulses "Hacer foto", acepta el permiso de cámara.

## Compilar en tu ordenador (opcional)

Con Android Studio instalado: `npm ci`, `npx cap sync android`, `npx cap open android` y en Android Studio **Build → Generate App Bundles or APKs → Build APK(s)**.

## Notas

- Los datos se guardan solo en cada dispositivo. En Ajustes ⚙ → **Descargar copia** se puede guardar o enviar una copia de seguridad, y recuperarla en otro dispositivo.
- `android/bee.keystore` es la firma de la app (contraseña `beelectura`). No la cambies: si cambia la firma, las actualizaciones no se pueden instalar encima de la versión anterior.
- El código de la app está en `www/index.html`; la lectura de fotos nativa en `android/app/src/main/java/cat/beelectura/app/LectorTextoPlugin.java`.
