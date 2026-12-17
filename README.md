# Aviso de Pago V.E.

Proyecto Android nativo inicial. Escucha únicamente las notificaciones del paquete de Mercado Pago Argentina (`com.mercadopago.wallet`) y lee en voz alta el título y el texto de la notificación.

## Importante
- No consulta la cuenta bancaria ni confirma que el dinero esté acreditado: anuncia el contenido que Android recibe como notificación.
- El formato de las notificaciones de Mercado Pago puede variar. Hay que probarlo con una transferencia real y ajustar la extracción si la app cambia el texto.
- Android requiere que el usuario active manualmente el acceso de notificaciones.
- No funciona dentro de Expo Go; utiliza un servicio nativo de Android.

## Crear APK desde GitHub
1. Sube todos los archivos de esta carpeta a un repositorio GitHub.
2. Abre la pestaña **Actions** y ejecuta **Construir APK** (o sube un commit a `main`).
3. Abre la ejecución terminada y descarga el artefacto `AvisoDePagoVE-debug`.
4. Descomprime el ZIP e instala `app-debug.apk` en Android.
5. Abre la app, toca **ACTIVAR ACCESO A NOTIFICACIONES**, habilita Aviso de Pago V.E. y acepta.
6. Envía una transferencia de prueba pequeña y comprueba el anuncio.

## Nota de Xiaomi
En Ajustes de batería, permite que Aviso de Pago V.E. funcione sin restricciones si el sistema detiene el servicio en segundo plano.
