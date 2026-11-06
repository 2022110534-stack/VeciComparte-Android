# VeciComparte – Aplicación móvil Android

**Universidad:** Universidad de Huánuco  
**Curso:** Desarrollo de Aplicaciones Móviles  
**Proyecto:** Hito 1 – Interfaces de usuario y navegación entre Activities  
**Modalidad:** Individual

## 1. Descripción del proyecto

VeciComparte es una aplicación móvil desarrollada en Android Studio utilizando Java y XML.

Su propósito es facilitar el préstamo de objetos entre vecinos de una comunidad, mediante interfaces que permiten explorar objetos disponibles, visualizar sus detalles y simular solicitudes de préstamo.

Esta primera etapa corresponde al Hito 1, enfocado en el diseño de interfaces, formularios, navegación y arquitectura MVC.

## 2. Objetivo

Desarrollar una aplicación Android con interfaces funcionales, formularios validados, navegación entre Activities y una lista de objetos implementada mediante RecyclerView.

## 3. Funcionalidades

- **Inicio:** presenta las opciones principales de navegación.
- **Registro:** permite ingresar los datos de un vecino y validar el formulario.
- **Explorar objetos:** muestra una lista de objetos de ejemplo mediante RecyclerView.
- **Detalle del objeto:** presenta la información del objeto seleccionado.
- **Publicar objeto:** permite completar y validar un formulario de publicación.
- **Solicitar préstamo:** permite seleccionar fechas e ingresar el motivo de una solicitud.
- **Mis solicitudes:** muestra solicitudes de ejemplo y sus estados.
- **Mi perfil:** permite completar y validar información personal.

## 4. Tecnologías utilizadas

- Android Studio
- Java
- XML
- Android SDK
- RecyclerView
- Git y GitHub

## 5. Arquitectura MVC

El proyecto utiliza una estructura básica de Modelo–Vista–Controlador:

**Modelo:** la clase `Objeto.java` representa la información de los objetos.

**Vista:** los archivos XML definen las interfaces y `ObjetoAdapter.java` presenta los elementos del RecyclerView.

**Controlador:** `ObjetoController.java` proporciona los datos de ejemplo. Las Activities gestionan los eventos del usuario y la navegación.

## 6. Navegación

La aplicación utiliza Intents explícitos para abrir las diferentes Activities.

El menú de opciones permite acceder a Explorar objetos, Mis solicitudes y Mi perfil.

Al seleccionar un objeto del RecyclerView, sus datos se envían a la pantalla de detalle mediante `putExtra()`.

## 7. Validación de formularios

Los formularios verifican que los campos obligatorios estén completos.

También se comprueban condiciones específicas, como el formato del correo electrónico, la confirmación de contraseña, la selección de opciones y las fechas de préstamo.

## 8. Datos de demostración

El proyecto utiliza datos de ejemplo definidos en el código.

En este Hito 1 no se implementa almacenamiento persistente, bases de datos ni conexión con servicios externos.

## 9. Ejecución

1. Clonar o descargar el repositorio.
2. Abrir el proyecto en Android Studio.
3. Esperar la sincronización de Gradle.
4. Seleccionar un emulador Android compatible.
5. Ejecutar la aplicación con Run.

## 10. Evidencias

Las capturas de funcionamiento estarán disponibles en la carpeta `evidencias/capturas/`.

Se incluirán capturas de las Activities, del menú de opciones y del RecyclerView.

## 11. Bitácora

El archivo `BITACORA.md` documenta los avances, dificultades y soluciones aplicadas durante el desarrollo.

## 12. Alcance

El proyecto corresponde exclusivamente al Hito 1 del curso.

Las operaciones de registro, publicación y solicitud son demostrativas y no almacenan información permanentemente.