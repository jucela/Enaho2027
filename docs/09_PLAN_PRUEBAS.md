# PLAN DE PRUEBAS — APLICATIVO ENAHO 2026

## 1. Pruebas Funcionales

### 1.1 Flujo Principal de Encuesta

| ID | Escenario | Pasos | Resultado Esperado |
|----|-----------|-------|-------------------|
| PF-001 | Login exitoso | Ingresar usuario/clave válidos | Acceso al menú principal |
| PF-002 | Seleccionar conglomerado | Elegir conglomerado de la lista | Se carga vivienda |
| PF-003 | Seleccionar vivienda | Elegir vivienda | Se carga hogar |
| PF-004 | Seleccionar hogar | Elegir hogar | Se abre cuestionario |
| PF-005 | Avanzar a siguiente pregunta | Presionar SIGUIENTE | Navega a siguiente |
| PF-006 | Retroceder a pregunta anterior | Presionar ANTERIOR | Navega a anterior |
| PF-007 | Guardar respuesta | Ingresar dato y avanzar | Dato persistido en BD |
| PF-008 | Completar cuestionario | Navegar hasta FIN | Estado = COMPLETADO |
| PF-009 | Cerrar y reabrir aplicación | Back press → reabrir | Estado restaurado |
| PF-010 | Cambiar de hogar | Seleccionar otro hogar | Contexto cambia correctamente |

### 1.2 Navegación entre Módulos

| ID | Escenario | Pasos | Resultado Esperado |
|----|-----------|-------|-------------------|
| PF-011 | Ir a ENAHO.01 | Menú → ENAHO.01 | Muestra módulo 01 |
| PF-012 | Ir a ENAHO.01A | Menú → ENAHO.01A | Muestra módulo 01A |
| PF-013 | Ir a ENAHO.01B | Menú → ENAHO.01B | Muestra módulo 01B |
| PF-014 | Ir a ENAHO.02 | Menú → ENAHO.02 | Muestra módulo 02 |
| PF-015 | Ir a ENAHO.04 | Menú → ENAHO.04 | Muestra módulo 04 |
| PF-016 | Ir a perceptions | Menú → Percepción | Muestra percepción |

### 1.3 Operaciones de Datos

| ID | Escenario | Pasos | Resultado Esperado |
|----|-----------|-------|-------------------|
| PF-017 | Agregar miembro | CAP200 → Nuevo | Miembro creado |
| PF-018 | Eliminar miembro | CAP200 → Eliminar | Miembro eliminado |
| PF-019 | Modificar jefe de hogar | Cambiar P201 | Datos actualizados |
| PF-020 | Limpiar respuesta | Limpiar campo | Campo vacío |
| PF-021 | Observaciones | Agregar observación | Observación guardada |

---

## 2. Pruebas de Estrés

### 2.1 Navegación Rápida

| ID | Escenario | Pasos | Resultado Esperado |
|----|-----------|-------|-------------------|
| PE-001 | Navegación rápida siguiente | Presionar SIGUIENTE 50 veces rápido | Sin ANR, sin crash |
| PE-002 | Navegación rápida anterior | Presionar ANTERIOR 50 veces rápido | Sin ANR, sin crash |
| PE-003 | Navegación alternada | Alternar SIGUIENTE/ANTERIOR 100 veces | Sin ANR, sin corrupción |
| PE-004 | Abrir/cerrar menú | Abrir/cerrar menú 50 veces | Sin memory leak |

### 2.2 Uso Prolongado

| ID | Escenario | Pasos | Resultado Esperado |
|----|-----------|-------|-------------------|
| PE-005 | Uso 1 hora | Trabajar sin cerrar 1 hora | Sin degradación |
| PE-006 | Uso 4 horas | Trabajar sin cerrar 4 horas | Sin OOM |
| PE-007 | Múltiples hogares | Trabajar con 10 hogares | Sin acumulación de datos |

### 2.3 Operaciones Pesadas

| ID | Escenario | Pasos | Resultado Esperado |
|----|-----------|-------|-------------------|
| PE-008 | Hogar con 8+ miembros | Crear 8 miembros, navegar | Sin ANR |
| PE-009 | Eliminar miembro con datos | Eliminar miembro con cap 400+ | Sin crash |
| PE-010 | Exportación grande | Exportar 100+ encuestas | Sin OOM |
| PE-011 | Importación grande | Importar archivo grande | Sin crash |

---

## 3. Pruebas de Conectividad

| ID | Escenario | Pasos | Resultado Esperado |
|----|-----------|-------|-------------------|
| PC-001 | Sin Internet | Desactivar WiFi/datos | Mensaje de error, no ANR |
| PC-002 | WiFi lento | Limitar ancho de banda | Progress bar, no ANR |
| PC-003 | Pérdida durante sync | Cortar Internet durante sync | Error manejado |
| PC-004 | Reconexión | Reconectar después de fallo | Reintento exitoso |
| PC-005 | Sin GPS | Desactivar GPS | Mensaje, funciona sin GPS |
| PC-006 | GPS débil | Señal GPS débil | Coordenadas approx |

---

## 4. Pruebas de GPS

| ID | Escenario | Pasos | Resultado Esperado |
|----|-----------|-------|-------------------|
| PG-001 | GPS encendido | Abrir cuestionario con GPS | Ubicación capturada |
| PG-002 | GPS apagado | Abrir cuestionario sin GPS | Funciona, sin ubicación |
| PG-003 | Cambio de ubicación | Moverse durante encuesta | Nueva ubicación registrada |
| PG-004 | Upload sin Internet | GPS activo sin Internet | Cola de reintentos |

---

## 5. Pruebas de Ciclo de Vida

| ID | Escenario | Pasos | Resultado Esperado |
|----|-----------|-------|-------------------|
| PV-001 | Rotación | Rotar durante encuesta | Estado preservado |
| PV-002 | Apagar pantalla | Apagar y encender | Estado restaurado |
| PV-003 | Back press | Presionar back | Confirmación, no pierde datos |
| PV-004 | Cerrar desde recientes | Cerrar app desde recientes | Datos persistidos |
| PV-005 | Llamada telefónica | Recibir llamada | Estado preservado |
| PV-006 | Notificación | Recibir notificación | Estado preservado |
| PV-007 | Múltiples instancias | Abrir 2 veces la app | Solo 1 instancia |

---

## 6. Pruebas de Seguridad

| ID | Escenario | Pasos | Resultado Esperado |
|----|-----------|-------|-------------------|
| PS-001 | PIN inválido | Ingresar PIN incorrecto | Bloqueado |
| PS-002 | Usuario incorrecto | Login con credenciales mal | Error |
| PS-003 | USB debugging | Conectar por USB | No exponer datos |
| PS-004 | APK extraído | Analizar APK | No hallar credenciales (actualmente SÍ) |

---

## 7. Pruebas Específicas para ANR

| ID | Escenario | Dispositivo | Condición | Métrica |
|----|-----------|-------------|-----------|---------|
| PA-001 | Navegar 50 veces | Dispositivo lento (RAM <2GB) | BD con 100+ registros | Tiempo respuesta < 5s |
| PA-002 | Eliminar miembro | Dispositivo lento | Hogar con 8+ miembros | Tiempo respuesta < 5s |
| PA-003 | Eliminar hogar | Dispositivo lento | BD > 10MB | Tiempo respuesta < 10s |
| PA-004 | Consultar mensajes | Sin Internet | Timeout configurado | No ANR |
| PA-005 | Rotar durante carga | Cualquier dispositivo | Datos cargando | No crash |

---

## 8. Métricas a Recolectar

| Métrica | Herramienta | Objetivo |
|---------|-------------|----------|
| Tiempo de carga de Fragment | Log con timestamps | < 2s |
| Tiempo de guardado | Log con timestamps | < 1s |
| Uso de memoria | Android Profiler | < 100MB en uso normal |
| FPS durante scroll | GPU profiling | > 30fps |
| ANR rate | Firebase Crashlytics | < 0.1% de sesiones |
| Crash rate | Firebase Crashlytics | < 1% de sesiones |
| Tiempo de respuesta de BD | SQLite timing logs | < 500ms por operación |
