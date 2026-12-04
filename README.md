# SobrApp

Proyecto semestral de Ingeniería de Software I (503354-1), Universidad de Concepción.
Plataforma para coordinar la donación de excedentes de alimentos entre Donantes
(ferias, panaderías, restaurantes, almacenes) y Receptores Verificados (comedores,
ollas comunes, hogares de acogida).

Esta primera implementación cubre el caso de uso **Aceptar solicitud** y sus casos
incluidos **Consultar solicitudes abiertas** y **Proponer horario recolección**.

## Estructura

- `src/sobrapp/dominio/`: clases del diagrama de clases de diseño. `Donante` recibe las operaciones de sistema.
- `src/sobrapp/Main.java`: demostración por consola con verificaciones.
- `modelos/`: fuentes PlantUML de todos los diagramas del informe.
- `informe/`: fuente LaTeX del informe de la Entrega 2.

## Ejecutar

Requiere JDK 17 o superior.

```sh
javac -d out $(find src -name "*.java")
java -cp out sobrapp.Main
```

## Integrantes

Kaori Encina, Joaquín Hernández, Enzo Levancini.
