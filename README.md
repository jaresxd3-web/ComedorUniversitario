# Sistema de Control de Comedor Universitario

## Descripción del proyecto

Sistema desarrollado en Java para gestionar el registro de estudiantes y controlar diariamente quiénes han sacado cupo en el comedor universitario y quiénes todavía no.

El sistema utiliza archivos de texto para almacenar la información, permitiendo conservar los registros aunque el programa se cierre.

## Objetivo

Desarrollar una aplicación sencilla que permita registrar estudiantes, consultar sus datos y llevar un control diario de los cupos del comedor universitario.

## Tecnologías utilizadas

- **Lenguaje:** Java.
- **Entorno de desarrollo:** Eclipse IDE.
- **Almacenamiento:** Archivos de texto (.txt).
- **Pruebas unitarias:** JUnit 5.
- **Control de versiones:** Git y GitHub.
- **Documentación:** JavaDoc.

## Funcionalidades

1. Registrar estudiantes.
2. Mostrar la lista de estudiantes registrados.
3. Buscar estudiantes mediante su código.
4. Registrar que un estudiante sacó su cupo diario.
5. Consultar quiénes sacaron cupo y quiénes no para una fecha determinada.
6. Mostrar el resumen de estudiantes con cupo y sin cupo.

## Estructuras de datos utilizadas

- **ArrayList:** permite almacenar y administrar las listas de estudiantes y registros de cupos.

## Almacenamiento de información

El sistema utiliza dos archivos de texto:

- `estudiantes.txt`: almacena el código, nombre y carrera de cada estudiante.
- `consumos.txt`: almacena el código del estudiante y la fecha en que sacó su cupo.

Los datos se guardan y recuperan mediante operaciones de lectura y escritura de archivos.

## Pruebas unitarias

Se utiliza JUnit 5 para comprobar el funcionamiento de diferentes operaciones del sistema:

- Búsqueda de un estudiante registrado.
- Búsqueda de un estudiante inexistente.
- Validación del registro de cupo para un estudiante inexistente.

## Documentación del proyecto

La documentación técnica fue generada mediante JavaDoc y contiene información sobre las clases, métodos y funcionamiento del código.

[Consultar documentación JavaDoc](doc/index.html)

## Autor

**Jubal Fares Gabriel Quispe Dueñas**

Proyecto Comedor Universitario.
