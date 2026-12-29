# Sistema de Control de Comedor Universitario

## Descripción
Sistema desarrollado en Java para controlar los cupos diarios del comedor universitario. Permite registrar estudiantes, consultar sus datos y verificar quiénes han sacado cupo y quiénes todavía no.

## Objetivo
Facilitar el control de los estudiantes que utilizan el servicio del comedor mediante registros almacenados en ficheros de texto.

## Tecnologías utilizadas
- Java.
- Eclipse IDE.
- Git y GitHub.
- JUnit 5.

## Funcionalidades
1. Registrar estudiantes.
2. Mostrar la lista de estudiantes.
3. Buscar estudiantes por código.
4. Registrar el cupo diario de un estudiante.
5. Mostrar los estudiantes con cupo y sin cupo según una fecha.

## Estructuras de datos
- `ArrayList`: almacenamiento de estudiantes y registros de cupos durante la ejecución.
- Búsqueda lineal: localización de estudiantes mediante su código.

## Almacenamiento de información
El sistema utiliza ficheros de texto:
- `estudiantes.txt`: almacena el código, nombre y carrera de cada estudiante.
- `consumos.txt`: almacena el código del estudiante y la fecha en que sacó cupo.

## Pruebas
Se implementaron pruebas unitarias con JUnit 5 para verificar:
- Búsqueda de estudiantes registrados.
- Búsqueda de estudiantes inexistentes.
- Validación del registro de cupos para estudiantes inexistentes.

**Resultado:** 3 pruebas aprobadas.

## Autor
Proyecto académico de Ingeniería de Sistemas.
