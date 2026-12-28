# Kata 4: servicio web con Javalin

Ingeniería de Software 2 (ULPGC) · HOUYAME LIAZIDI DAOUDI

## Objetivo

Exponer operaciones Java como servicio web con Javalin, separando la lógica de la entrada HTTP y de la conversión a JSON.

## Vídeo explicativo

https://youtu.be/Y8iMtr5XnGA

## Dependencias

- JDK 26 o superior
- Maven
- Javalin 7.2.4
- Gson 2.15.0

## Compilar y ejecutar

1. Abrir el proyecto en IntelliJ IDEA y recargar Maven (`Ctrl+Shift+O`).
2. Compilar con `Ctrl+F9`.
3. Ejecutar `software.ulpgc.katas.Main`. El servicio escucha en el puerto 8081.

## Rutas

| Método | Ruta | Datos | Respuesta |
|---|---|---|---|
| GET | `/hola/{name}` | nombre en la ruta | 200, texto |
| GET | `/fibonacci?n=` | `n` entero entre 1 y 47 | 200, JSON; 400 si `n` no es válido |

El límite de 47 evita desbordar el tipo `int`.

## Ejemplos (PowerShell)

```
curl.exe -i "http://localhost:8081/hola/Ana"
```
Respuesta: 200 `Hola Ana!!!`

```
curl.exe -i "http://localhost:8081/fibonacci?n=10"
```
Respuesta: 200 `[0,1,1,2,3,5,8,13,21,34]`

```
curl.exe -i "http://localhost:8081/fibonacci?n=abc"
```
Respuesta: 400 `{"error":"El parámetro n debe estar entre 1 y 47"}`

## Estructura (`software.ulpgc.katas`)

- `application.domain.FibonacciSeries`: calcula la serie.
- `application.ports.SeriesSerializer`: puerto de serialización.
- `application.UseCase`, `application.usecases.FibonacciCalculationUseCase`: validación y caso de uso, sin Javalin ni Gson.
- `infrastructure.adapters.JsonSeriesSerializer`: serialización con Gson.
- `infrastructure.adapters.endpoints`: manejadores de las rutas.
- `Main`: arranca el servidor y registra las rutas.
- `UseCaseDemo`: prueba el caso de uso sin servidor.

## Flujo Git

Trabajo en `develop` e integración en `main` con merge `--no-ff`.

## Repeticiones

| Repetición | Mensaje de validación |
|---|---|
| 1 | `n debe ser un entero entre 1 y 47` |
| 2 | Repositorio clonado |
| 3 | Versión final, grabada en vídeo |
