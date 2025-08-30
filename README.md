# EjtreamApp (Android, Jetpack Compose)

Base UI para una app de ventas de servicios de streaming inspirada en tus capturas (saldo, pasarelas, buscador, lista de productos, zona de emails, panel e inbox).

## Módulos (capas)
- `ui/` (pantallas Compose: Control, Tienda, Inbox, Zona de Emails, Login)
- `data/` (models, repository con datos en memoria)
- `domain/` (usecases)

## Cómo abrir
1. Android Studio > Open > carpeta `EjtreamApp`.
2. Sincroniza Gradle (compileSdk 34, minSdk 24, Kotlin 1.9.24).
3. Ejecuta. La app inicia en la pestaña **Tienda VIP**.

## Notas
- Navegación inferior con 4 tabs (Control, Tienda VIP, Inbox, WhatsApp). WhatsApp abre el navegador/app con `wa.me` como placeholder.
- Acciones de negocio (pago real, login real, búsqueda de PIN) están marcadas como **TODO** para futuras iteraciones.