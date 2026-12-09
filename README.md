# 📚 Revistas UTEQ

Aplicación móvil nativa para **Android (Kotlin)** que permite consultar las revistas científicas de la **Universidad Técnica Estatal de Quevedo (UTEQ)**, sus ediciones y los artículos publicados, consumiendo servicios web REST con información real.

---

## 📸 Capturas de pantalla

<!-- Coloca aquí tu primera imagen -->
<!-- Ejemplo: ![Listado de revistas](capturas/revistas.png) -->
<img width="281" height="445" alt="image" src="https://github.com/user-attachments/assets/d969af39-9b7a-4844-967f-155db177d53c" />


<!-- Coloca aquí tu segunda imagen -->
<!-- Ejemplo: ![Artículos de una edición](capturas/articulos.png) -->
<img width="280" height="585" alt="image" src="https://github.com/user-attachments/assets/80eb5103-af56-40ef-8f2c-b45f6c7d007b" />


---

## 🚀 Funcionalidades

- **Listado de revistas:** portada, nombre, sigla y descripción de cada revista.
- **Listado de ediciones:** al elegir una revista se envía su `journal_id` mediante `Intent` y se muestran sus volúmenes, números y fechas de publicación.
- **Listado de artículos:** al elegir una edición se envía su `issue_id` y se muestran los artículos con sección, autores, fecha, DOI y formatos disponibles.
- **Resumen del artículo:** diálogo con el abstract completo.
- **Lectura en HTML:** visor integrado con `WebView`, restringido al dominio de la UTEQ.
- **Descarga de PDF:** el archivo se descarga con Volley, se guarda en la carpeta *Descargas* del teléfono y se puede abrir desde la propia app.
- **Manejo de errores:** mensajes de carga, ausencia de resultados, falta de conexión, tiempo de espera agotado y botón **Reintentar**.
- **DOI interactivo:** al tocarlo abre el enlace en el navegador.

---

## 🛠️ Tecnologías

| Componente | Uso |
|---|---|
| Kotlin | Lenguaje principal |
| Android Studio | Entorno de desarrollo |
| Volley | Consumo de servicios REST y descarga de PDF |
| Glide | Carga y caché de portadas |
| RecyclerView + Adapter + ViewHolder | Listados |
| Material Design 3 | Interfaz (tarjetas, botones, barra superior) |
| ViewBinding | Acceso seguro a las vistas |
| WebView | Visualización del contenido HTML |
| MediaStore | Guardado de PDF en Descargas |

Versiones: `minSdk 29` · `targetSdk 34` · `compileSdk 34`

---

## 🌐 Servicios consumidos

Base: `https://revistas.uteq.edu.ec/ws/`

| Servicio | Parámetro | Descripción |
|---|---|---|
| `journals.php` | — | Lista de revistas |
| `issues.php` | `j_id` (journal_id) | Ediciones de una revista |
| `pubs.php` | `i_id` (issue_id) | Artículos de una edición |

No hay datos estáticos ni identificadores fijos: toda la información y la navegación dependen de las respuestas del servidor.

---

## 🏗️ Arquitectura

```
com.uteq.revistas
├── api/        ApiClient.kt      → servicio común de Volley (JSON y archivos)
│               JsonExt.kt        → utilidades para leer JSON
├── model/      Journal.kt        → modelo de revista
│               Issue.kt          → modelo de edición
│               Article.kt        → modelo de artículo
├── adapter/    JournalAdapter.kt → adaptador de revistas
│               IssueAdapter.kt   → adaptador de ediciones
│               ArticleAdapter.kt → adaptador de artículos
├── ui/         BaseListActivity.kt → pantalla base (carga, vacío, error, reintento)
│               JournalsActivity.kt → pantalla 1: revistas
│               IssuesActivity.kt   → pantalla 2: ediciones
│               ArticlesActivity.kt → pantalla 3: artículos
│               ViewerActivity.kt   → visor HTML
└── utils/      Links.kt          → validación de enlaces y guardado de PDF
```

### Flujo de navegación

```
JournalsActivity ──(journal_id)──▶ IssuesActivity ──(issue_id)──▶ ArticlesActivity
                                                                    ├─ Resumen (diálogo)
                                                                    ├─ HTML  (ViewerActivity)
                                                                    └─ PDF   (descarga a Descargas)
```

### Decisiones de diseño

- **Un único servicio de Volley** (`ApiClient`) con una sola cola de peticiones, reutilizado por las tres pantallas para evitar código duplicado.
- **Pantalla base** (`BaseListActivity`) que centraliza el manejo de estados: cargando, lista, sin resultados y error con reintento.
- **Modelos y adaptadores independientes** por cada entidad.
- **Seguridad:** el visor HTML y la descarga de PDF solo aceptan enlaces `https` del dominio `revistas.uteq.edu.ec`.

---

## ▶️ Cómo ejecutar el proyecto

1. Clona el repositorio:
   ```bash
   git clone https://github.com/TU_USUARIO/TU_REPOSITORIO.git
   ```
2. Abre la carpeta con **Android Studio** (*File → Open*).
3. Espera a que termine la sincronización de Gradle (requiere Internet).
4. Conecta un teléfono con Depuración USB o inicia un emulador (Android 10 o superior).
5. Pulsa **Run ▶**.

### Generar el APK

*Build → Build Bundle(s) / APK(s) → Build APK(s)*
El archivo queda en `app/build/outputs/apk/debug/app-debug.apk`.

---

## ✅ Pruebas realizadas

| Prueba | Resultado |
|---|---|
| Carga del listado de revistas con portada | ✔ |
| Navegación a ediciones de distintas revistas (los datos cambian) | ✔ |
| Navegación a artículos de distintas ediciones | ✔ |
| Visualización del resumen | ✔ |
| Lectura del contenido HTML | ✔ |
| Descarga y apertura de PDF | ✔ |
| Modo avión: mensaje de falta de conexión y botón Reintentar | ✔ |
| Edición sin artículos: mensaje de "sin resultados" | ✔ |
| Prueba en teléfono físico | ✔ |

---
