# Proyecto App Android - Gestión de Workouts

En este proyecto hemos implementado **todos los apartados exigidos en la rúbrica**, cuidando tanto la funcionalidad como la arquitectura del código y la experiencia de usuario.

---

## Características Principales

* **Efectos de sonido:** Feedback auditivo al iniciar la aplicación y al interactuar con los botones.
* **Diseño Responsive (Tablets):** Layouts adaptados para pantallas grandes en las vistas de *Login* y *Workouts* (visualizables colocando el dispositivo móvil en modo horizontal).
* **Soporte Multi-idioma:** Cambio dinámico entre **Castellano**, **Euskera** e **Inglés**. *(Nota: Debido a limitaciones de tiempo, es posible que alguna traducción requiera revisión).*
* **Modo Claro / Oscuro:** Personalización visual persistente en la aplicación.
* **Lógica de Progreso en Ejercicios:** Siguiendo las indicaciones de clase, no es posible completar un ejercicio sin haber terminado los anteriores. Por ello, al marcar un ejercicio como completado (ej. el ejercicio 4), se marcan automáticamente como completados todos los previos (1, 2 y 3).

---

## Credenciales de Prueba

Puedes probar los distintos roles de la aplicación utilizando las siguientes cuentas:

| Rol | Correo Electrónico | Contraseña |
| :--- | :--- | :--- |
| **Cliente** | `alejandro@gmail.com` | `1234` |
| **Entrenador (Admin)** | `carlos@gmail.com` | `1234` |

---

## Detalles Técnicos y Arquitectura

* **Estructura del Proyecto:** Código organizado modularmente por paquetes según su responsabilidad (`activities`, `adapters`, `room`, etc.).
* **Navegación y Reutilización:** Gestión de pantallas mediante *Activities*, apoyadas por el uso de un *Fragment* compartido para la cabecera. Además, se reutilizan los layouts del perfil cliente para el entrenador, habilitando controles adicionales de forma dinámica.
* **Gestión CRUD (Modo Entrenador/Admin):** En lugar de crear vistas nuevas desde cero, las operaciones CRUD se integran sobre los layouts existentes mediante botones de acción que únicamente son visibles al iniciar sesión como entrenador.
* **Control de Errores y Validaciones:**
  * Uso de bloques `try-catch` para garantizar la estabilidad ante excepciones.
  * **Registro:** Validación de formato de correo electrónico y restricción de solo letras para nombre y apellidos. *(Nota: Por acuerdo en clase, el registro está limitado exclusivamente a clientes; los entrenadores no pueden registrarse desde la app).*
  * **Fechas:** Validación estricta del formato de fecha introducido manualmente (sin selector de calendario) con mensajes de error descriptivos ante entradas inválidas.
* **Convenciones de Código:** Aunque los identificadores y variables se han nombrado en castellano, se han añadido al diccionario del proyecto para mantener el código limpio de *warnings* (siendo conscientes de que el estándar recomendado en la industria es el inglés).

---

## Notas Importantes de Uso

> **Persistencia de Ajustes (Idioma y Tema):**  
> Para que los cambios de **modo claro/oscuro** o de **idioma** se apliquen y guarden de forma persistente, es necesario pulsar el botón **"Actualizar datos"**. Por seguridad, esta acción requerirá introducir siempre la contraseña actual del usuario.

> **Visualización de Ejercicios en Workouts:**  
> Siguiendo estrictamente la rúbrica, en el listado de ejercicios se muestra su **descripción** y no su título. Ten esto en cuenta al editar un ejercicio como entrenador, ya que si modificas el título pero no la descripción, el cambio no será visible en dicha lista.

---

*Esperamos que el resultado cumpla con todas las expectativas de la rúbrica para optar a la máxima calificación.*
