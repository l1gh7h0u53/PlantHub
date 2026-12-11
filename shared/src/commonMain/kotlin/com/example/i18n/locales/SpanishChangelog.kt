/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */

package com.example.i18n.locales

import com.example.i18n.ChangelogStrings
import com.example.i18n.LocalizedReleaseHighlight
import com.example.i18n.LocalizedReleaseStrings
import com.example.i18n.ReleaseBadgeKind

/**
 * Spanish release history bundle lazily loaded when opening the changelog screen.
 *
 * Yes, even the historical release notes are translated across 28 languages because
 * half-measures stopped being an option three milestones ago.
 */
val SpanishChangelog: ChangelogStrings by lazy {
    ChangelogStrings(
        screenTitle = "Notas de la Versión",
        screenSubtitle = "Novedades y mejoras en PlantHub",
        dialogTitle = "Historial de Versiones",
        dialogSubtitle = "Evolución y mejoras de arquitectura",
        closeButton = "Cerrar Historial",
        architectureHeader = "Arquitectura",
        statusCurrent = "ACTUAL",
        statusStable = "ESTABLE",
        statusFoundation = "BASE",
        releases = listOf(
            LocalizedReleaseStrings(
                version = "v2.0.1",
                badgeKind = ReleaseBadgeKind.CURRENT,
                releaseTitle = "Modo Adaptativo Automático para Tableta y Plegable, Bisagra Segura y Multicolumna",
                date = "Diciembre de 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Motor Adaptativo Automático sin Interruptores",
                        description = "Se añadió AdaptiveWindowSpec junto con Jetpack WindowManager WindowInfoTracker para activar automáticamente diseños Compact, Medium (>= 600dp), Expanded (>= 840dp), Book y Tabletop sin ajustes manuales."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Flota de Plantas y Rastreador de Luz en Paralelo",
                        description = "Muestra la lista de plantas junto al rastreador en tabletas y plegables Book, oculta selectores duplicados, activa 2 columnas en Medium y divide controles limpios sobre la bisagra Tabletop."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bóveda Fotográfica, Ajustes e Idiomas Multicolumna",
                        description = "Cuadrículas responsivas de 2 y 3 columnas en la Bóveda con analítica paralela, Ajustes en dos columnas equilibradas y selector de idiomas ampliado para pantallas grandes."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Barra Flotante, Giro RTL y Reflujo de Píldoras",
                        description = "Amplía y separa la barra inferior flotante alrededor de bisagras verticales, invierte paneles Book en RTL, añade FlowRow en píldoras estrechas y protege el tour y bloqueo biométrico del pliegue."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Correcciones de Diseño y Pruebas Robolectric",
                        description = "Corregida la referencia de postura en Ajustes, cierres de bloques y márgenes de pestañas Book, verificados mediante la nueva suite AdaptiveLayoutSpecTest."
                    )
                ),
                architecturalSummary = "KMP AdaptiveWindowSpec • WindowInfoTracker Book & Tabletop • Flota + Rastreador Paralelos • Bóveda y Ajustes Multicolumna • RTL Plegable • Versión 2.0.1"
            ),
            LocalizedReleaseStrings(
                version = "v2.0.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Localización en 28 idiomas, RTL real, bloqueo biométrico y píldoras sin borde externo",
                date = "Diciembre de 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight(
                        title = "Suite completa en 28 idiomas",
                        description = "Todas las pantallas, notificaciones, chip en vivo, recorrido, privacidad e historial traducidos a 28 idiomas con detección de idioma, orden alfabético y formatos 0–9."
                    ),
                    LocalizedReleaseHighlight(
                        title = "RTL real integral y protección cursiva",
                        description = "Sincronización RTL para árabe y persa, medidores y gráficos invertidos, aislamiento Bidi para métricas mixtas e icono de reproducción universal conservado."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Bloqueo biométrico de la app y bóveda",
                        description = "Protege la bóveda de fotos y toda la app con huella, rostro o PIN del dispositivo con autobloqueo en segundo plano y escudo FLAG_SECURE."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Selectores en píldora elásticos sin barrera externa",
                        description = "Tema, Monet, Alertas y Chip en Vivo ahora usan píldoras con rebote elástico y cambio de color, eliminando el contorno exterior para un diseño más limpio."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Limpieza estable y permisos automáticos",
                        description = "Se retiraron las alertas de prueba Beta y plantas de ejemplo para un inicio vacío limpio, pidiendo permiso de notificaciones automáticamente al activarlas."
                    ),
                    LocalizedReleaseHighlight(
                        title = "Correcciones, documentación y secretos sutiles",
                        description = "Corregidas carreras al cerrar la base y toques en gráficos RTL, ampliados los comentarios de código y escondidos con discreción un par de secretos."
                    )
                ),
                architecturalSummary = "i18n KMP 28 idiomas • RTL Real y Bidi • BiometricPrompt y FLAG_SECURE • Píldoras M3 sin borde • Inicio vacío • Versión 2.0.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.9.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Edición de Emergencia, Rendimiento Integral y Estabilidad",
                date = "Noviembre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("Edición de Emergencia en Seguimiento", "Se reemplazó el botón Compartir por un flujo M3 Expressive de dos pasos para corregir identificador, variedad y contador de días sin borrar registros ni fotos."),
                    LocalizedReleaseHighlight("SQLite WAL y Restauración por Lotes", "Se activó Write-Ahead Logging en Room, inserciones en lotes atómicos para JSON/CSV/ZIP y copias temporales .tmp."),
                    LocalizedReleaseHighlight("Temporizador Sin Desperdicio y UI Aislada", "El pulso de 1 segundo solo se ejecuta bajo demanda, sincronizando preferencias del servicio y aislando recomposiciones de LivePhotoperiodSection."),
                    LocalizedReleaseHighlight("E/S en Segundo Plano y Bóveda Optimizada", "Importación de fotos, comprobación de archivos y copias movidas a hilos de fondo con decodificación reducida de miniaturas."),
                    LocalizedReleaseHighlight("Formateadores en Caché y Búferes Gráficos", "Formateadores ThreadLocal (NSDateFormatter en caché en iOS), matrices acotadas y reutilización de Path/PathEffect."),
                    LocalizedReleaseHighlight("Corrección de Fallos y Pulido Oculto", "Se corrigió un fallo FlowRow NoSuchMethodError en Ajustes y se escondió un discreto detalle visual adaptado al sistema para ojos curiosos.")
                ),
                architecturalSummary = "Edición de Emergencia • SQLite WAL y TX por Lotes • Pulso Bajo Demanda • Coil Optimizado • Versión 1.9.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.8.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Arquitectura Técnica, Auditoría de Seguridad, Licencia MIT y Pulido",
                date = "Octubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("Núcleo Kotlin Multiplatform y Compose Multiplatform", "Migración de Room con BundledSQLiteDriver, modelos, motor de luz y UI compartida a :shared para Android, Desktop e iOS."),
                    LocalizedReleaseHighlight("Tour Rediseñado y Alineación Sin Colisiones", "Tarjetas con viñetas claras, Guía Simple / Detalles Técnicos y pesos flexibles en encabezados."),
                    LocalizedReleaseHighlight("Documentación Técnica Completa", "KDoc y notas matemáticas en DAOs, LightCycleEngine y PlantViewModel sobre ciclos de 24h y consultas O(1)."),
                    LocalizedReleaseHighlight("Verificación 100% Offline y Licencia MIT", "Auditoría confirmando cero permisos de red, cero telemetría y licencia abierta MIT."),
                    LocalizedReleaseHighlight("Alto Contraste en Modo Oscuro y Monet", "Contenedores sólidos de alto contraste en Bóveda, etapas y pestañas de navegación.")
                ),
                architecturalSummary = "Kotlin Multiplatform (:shared) • Room KMP • Tour Rediseñado • Documentación Técnica • Contraste AAA • 1.8.0"
            ),
            LocalizedReleaseStrings(
                version = "v1.7",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Tour Interactivo, Centro Plegable Exportar/Importar y Alto Contraste",
                date = "Octubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("Paquete ZIP con Fotos Originales y Base de Datos", "Exporta y restaura toda tu base junto con fotos sin comprimir en archivos .zip portables."),
                    LocalizedReleaseHighlight("Detección Automática Universal de CSV", "Identifica tablas CSV independientes, normaliza encabezados y enlaza cultivares automáticamente."),
                    LocalizedReleaseHighlight("Tour Interactivo en el Primer Inicio", "Recorrido guiado por pasos repetible en cualquier momento desde Ajustes."),
                    LocalizedReleaseHighlight("Jardín Inicial Limpio", "Sin plantas precargadas automáticamente, ofreciendo un botón centrado para añadir la primera."),
                    LocalizedReleaseHighlight("Centro Plegable de Exportar/Importar", "Exportaciones manuales, ZIP y restauración unificados bajo una tarjeta animada."),
                    LocalizedReleaseHighlight("Refinamientos en Nuevo Cultivar", "Iconos ordenados alfabéticamente, lista segmentada de sustratos y botón rojo Cancelar."),
                    LocalizedReleaseHighlight("Mejora de Legibilidad Oscuro y Monet", "Mayor contraste en barra inferior, tarjetas de bóveda y diálogo de etapa.")
                ),
                architecturalSummary = "Paquetes ZIP • CSV Automático • Tour Interactivo • Jardín Limpio • Centro Plegable • Contraste Alto"
            ),
            LocalizedReleaseStrings(
                version = "v1.6.1",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Motor de Importación JSON y CSV Multitabla",
                date = "Octubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("Fila de Importación Manual en Ajustes", "Botones redondeados para Importar JSON e Importar CSV."),
                    LocalizedReleaseHighlight("Autodetección CSV Multitabla", "Detecta # TABLE: PLANTS, CARE_LOGS, PHOTOS y REMINDER_SETTINGS además de tablas individuales."),
                    LocalizedReleaseHighlight("Ingesta Multiesquema JSON", "Compatible con claves careLogs/logs, photos/photoEntries y estructuras envueltas."),
                    LocalizedReleaseHighlight("Enlace Automático de Claves Foráneas", "Conserva el 100% de los registros asociándolos al primer cultivar restaurado."),
                    LocalizedReleaseHighlight("Marcadores Botánicos para Fotos Faltantes", "Tarjetas elegantes conservando día, etapa, altura y notas."),
                    LocalizedReleaseHighlight("Vista Previa de Seguridad", "Muestra el conteo exacto de registros antes de sobrescribir."),
                    LocalizedReleaseHighlight("Expansión Inmediata del Historial", "Muestra todo el historial de cuidados tras importar.")
                ),
                architecturalSummary = "Importación JSON/CSV • Selector SAF • Remapeo de IDs • Vista Previa Segura"
            ),
            LocalizedReleaseStrings(
                version = "v1.6",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Grupos de Botones M3 Expressive, Servicio en Segundo Plano y Diseño Redondeado",
                date = "Octubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("Grupos Conectados con Borde M3 Expressive", "Contenedor delineado con divisores y transformación de forma al pulsar."),
                    LocalizedReleaseHighlight("Servicio Continuo para Chip en Vivo", "LightCycleTickerService actualiza el conteo en Android 16 sin congelarse."),
                    LocalizedReleaseHighlight("Grupos Conectados Unificados en Ajustes", "Alertas de 48h y Chip en Vivo unificados con el estilo de Tema y Monet."),
                    LocalizedReleaseHighlight("Diálogo Compacto de Etapa de Crecimiento", "Filas de una línea con insignias de horas de fotoperiodo."),
                    LocalizedReleaseHighlight("Opciones de Cuidado Simplificadas", "Bordes redondeados de 24dp y 26dp más cómodos."),
                    LocalizedReleaseHighlight("Diálogos Totalmente Redondeados", "Estilo CircleShape aplicado a botones, campos y tarjetas diarias.")
                ),
                architecturalSummary = "Grupos M3 Delineados • LightCycleTickerService • Diálogos Redondeados"
            ),
            LocalizedReleaseStrings(
                version = "v1.5",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Progreso Ondulado en Android 16 y Transiciones por Alarma",
                date = "Octubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("Notification.ProgressStyle de Android 16", "Indicador ondulado con icono de fase y respaldo estándar en versiones previas."),
                    LocalizedReleaseHighlight("Grupos de Botones con Física de Forma", "Transiciones animadas para Modo de Tema y Colores Monet."),
                    LocalizedReleaseHighlight("Estética Redondeada en Seguimiento", "Botones de cuidado, temporizador y chips del mapa de calor redondeados."),
                    LocalizedReleaseHighlight("Chip en Vivo con Sol, Luna y Conteo", "Iconos Light Mode y Nightlight junto al temporizador."),
                    LocalizedReleaseHighlight("AlarmManager Exacto en Transiciones", "Evita temporizadores negativos (-00:01) al cambiar de fase con la app cerrada."),
                    LocalizedReleaseHighlight("Alertas Compactas de Una Línea", "Notificaciones limpias de riego 48h y mantenimiento.")
                ),
                architecturalSummary = "Android 16 ProgressStyle • Grupos M3 • Chip Sol/Luna • AlarmManager Exacto"
            ),
            LocalizedReleaseStrings(
                version = "v1.4",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Notificación en Vivo, Exportación Completa, Pausa de Mantenimiento y Etapas",
                date = "Octubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("Notificación en Vivo y Chip de Estado", "Cuenta regresiva y progreso en la barra de estado y bloqueo."),
                    LocalizedReleaseHighlight("Exportación JSON y CSV de Room", "Respaldo local completo mediante el selector SAF."),
                    LocalizedReleaseHighlight("Auto-Pausa de Mantenimiento", "Pausa al fin de la fase oscura con confirmación para reanudar."),
                    LocalizedReleaseHighlight("Alertas de Hidratación cada 48h", "Recordatorios cuando pasan 48 horas desde el último riego."),
                    LocalizedReleaseHighlight("Línea de Cuidados Diaria", "Enfoque limpio en las acciones de hoy con acceso al historial completo."),
                    LocalizedReleaseHighlight("Protección contra Cambios Accidentales de Etapa", "Solo modificable desde el diálogo de confirmación."),
                    LocalizedReleaseHighlight("Selector Híbrido de Sustrato", "Menú con mezclas estándar y texto editable."),
                    LocalizedReleaseHighlight("Selector de Hora Material 3", "Diálogo horario intuitivo para programar el encendido."),
                    LocalizedReleaseHighlight("Curva Interactiva de Días en Bóveda", "Gráfico ampliable con miniaturas en cada punto.")
                ),
                architecturalSummary = "Android 16 Live Updates • Exportador SAF • Pausa de Mantenimiento • Alertas 48h"
            ),
            LocalizedReleaseStrings(
                version = "v1.3",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Cámara Privada, Bloqueo de Hitos de 7 Días y M3 Expressive",
                date = "Octubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("Almacenamiento Privado de Cámara", "Las fotos nunca se filtran ni ensucian la galería pública."),
                    LocalizedReleaseHighlight("Persistencia Automática en Room", "Registro automático con fecha, etapa, día y altura."),
                    LocalizedReleaseHighlight("Bloqueo Semanal cada 7 Días", "Primeros 7 días visibles y luego hitos semanales para comparación clara."),
                    LocalizedReleaseHighlight("Rediseño M3 Expressive en Ajustes y Bóveda", "Insignias tonales e indicadores de aislamiento."),
                    LocalizedReleaseHighlight("Conservación tras Actualizaciones", "Tus plantas se conservan entre versiones sin reinicios."),
                    LocalizedReleaseHighlight("FAB de Cámara con Menú Desplegable", "Un solo botón expande Adjuntar Foto y Tomar Foto Diaria."),
                    LocalizedReleaseHighlight("Acordeón de Privacidad y Manifiesto", "Declaración completa de funcionamiento 100% offline.")
                ),
                architecturalSummary = "Sandbox Privado • Bloqueo 7 Días • SQLite Room Offline • M3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v1.2",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Icono Oficial de Cannabis, Navegación Elástica y Pulido",
                date = "Octubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("Icono Vectorial Oficial Material Symbols", "Compatible con iconos temáticos en Android 13+."),
                    LocalizedReleaseHighlight("Barra Inferior Flotante Elástica", "Física de resorte con 4 pestañas ergonómicas."),
                    LocalizedReleaseHighlight("Botones Flotantes Elevados", "Ubicados 96dp por encima de la barra sin superposiciones."),
                    LocalizedReleaseHighlight("Mejoras en Nuevo Cultivar", "Cuadrícula ordenada, selector A.M./P.M. y botones redondeados."),
                    LocalizedReleaseHighlight("Registro de Cambios Integrado", "Historial completo accesible desde Ajustes."),
                    LocalizedReleaseHighlight("Motor de Notificaciones y Temas", "Persistencia de tema Oscuro/Claro y Monet.")
                ),
                architecturalSummary = "SQLite Room 100% Offline • Material 3 Expressive • Cero Dependencias Externas"
            ),
            LocalizedReleaseStrings(
                version = "v1.0",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Lanzamiento de Producción e Interfaz Expressive",
                date = "Octubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("Bóveda Interactiva de Progreso", "Comparaciones de crecimiento antes y después cada 7 días."),
                    LocalizedReleaseHighlight("HUD de Ciclo de Luz en Tiempo Real", "Controles Iniciar, Pausar y Reiniciar para 18/6, 12/12 y 20/4."),
                    LocalizedReleaseHighlight("Mapa de Calor estilo GitHub", "Vistas de 16 semanas, mensual y anual."),
                    LocalizedReleaseHighlight("Exportador de Reportes .txt Offline", "Comparte informes en texto plano sin cuentas ni nube.")
                ),
                architecturalSummary = "Room en Dispositivo • Cero Nube • Material 3 Expressive"
            ),
            LocalizedReleaseStrings(
                version = "v0.9",
                badgeKind = ReleaseBadgeKind.STABLE,
                releaseTitle = "Motor de Fotoperiodo y Alertas Inteligentes",
                date = "Octubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("Preajustes de Ciclo", "Rutinas para Plántula, Vegetativo (18/6), Floración (12/12) y Auto (20/4)."),
                    LocalizedReleaseHighlight("Alarmas Locales Precisas", "Recordatorios locales de riego y cambio de luz sin internet.")
                ),
                architecturalSummary = "Sincronizado con el reloj del sistema Android."
            ),
            LocalizedReleaseStrings(
                version = "v0.8",
                badgeKind = ReleaseBadgeKind.FOUNDATION,
                releaseTitle = "Base Central y Tema Monet",
                date = "Octubre 2026",
                highlights = listOf(
                    LocalizedReleaseHighlight("Barra de Menú Inferior Flotante", "Navegación ergonómica para uso a una mano."),
                    LocalizedReleaseHighlight("Color Dinámico y Modo Oscuro", "Soporte completo para Modo Oscuro, Claro y Android 12+ Monet.")
                ),
                architecturalSummary = "Cero degradados • Superficies planas de alto contraste • Tipografía Material 3."
            )
        )
    )
}
