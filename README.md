# 🎬 CineApp

Sistema de gestión de cine por consola desarrollado en **Java**, aplicando los principios fundamentales de **Programación Orientada a Objetos (POO)**.

---

## 📋 Descripción

CineApp permite administrar clientes, películas, funciones y la compra de entradas desde la terminal. El sistema valida la disponibilidad de asientos en tiempo real y genera reportes de ventas con recaudación por función.

---

## 🗂️ Estructura del proyecto

```
CineApp/
└── src/
    ├── app/
    │   └── Main.java              # Punto de entrada de la aplicación
    ├── model/
    │   ├── Persona.java           # Clase abstracta base (padre)
    │   ├── Cliente.java           # Hereda de Persona
    │   ├── Pelicula.java          # Datos de una película
    │   ├── Funcion.java           # Proyección con control de asientos
    │   ├── Entrada.java           # Ticket de compra
    │   └── TipoEntrada.java       # Enum: NORMAL / ESTUDIANTE
    ├── service/
    │   └── CineService.java       # Lógica de negocio y menú principal
    └── util/
        └── Consola.java           # Utilidad Scanner (patrón Singleton)
```

---

## ⚙️ Requisitos

- Java **JDK 17** o superior
- Terminal / consola del sistema operativo

---

## 🚀 Compilación y ejecución

### 1. Clonar o descomprimir el proyecto

```bash
unzip CineApp.zip
cd CineApp
```

### 2. Compilar todos los archivos

```bash
javac -d out -sourcepath src \
  src/app/Main.java \
  src/model/*.java \
  src/service/*.java \
  src/util/*.java
```

### 3. Ejecutar la aplicación

```bash
java -cp out app.Main
```

---

## 🖥️ Menú principal

Al iniciar la aplicación se muestra el siguiente menú:

```
┌──────────────────────────────────────────┐
│               MENÚ PRINCIPAL             │
├──────────────────────────────────────────┤
│  1) Crear cliente                        │
│  2) Ver cartelera                        │
│  3) Comprar entrada                      │
│  4) Ver entradas del cliente             │
│  5) Reporte de ventas                    │
│  0) Salir                                │
└──────────────────────────────────────────┘
```

### Flujo de uso recomendado

1. **Crear un cliente** (opción 1) antes de intentar comprar una entrada.
2. **Ver la cartelera** (opción 2) para conocer los IDs de las funciones disponibles.
3. **Comprar una entrada** (opción 3) indicando cliente, función, asiento y tipo.
4. **Ver las entradas** (opción 4) para verificar las compras de un cliente.
5. **Consultar el reporte** (opción 5) para ver la recaudación total por función.

---

## 🧩 Conceptos de POO aplicados

| Concepto | Implementación |
|---|---|
| **Clase abstracta** | `Persona` define `mostrarInfo()` como método abstracto |
| **Herencia** | `Cliente extends Persona` |
| **Polimorfismo** | `List<Persona> personas` → llamada polimórfica a `mostrarInfo()` |
| **Encapsulación** | Atributos `private/protected` con getters en todas las clases |
| **Colecciones** | `List<Entrada>`, `List<Funcion>`, `List<Persona>` |
| **Enum** | `TipoEntrada` con precios asociados (NORMAL / ESTUDIANTE) |
| **Map** | `Map<String, Cliente>` para búsqueda eficiente por nombre |
| **Singleton** | `Consola` provee una única instancia de `Scanner` |
| **try/catch** | Manejo de `NumberFormatException` en lectura de enteros |

---

## ✅ Validaciones implementadas

- No se puede comprar una entrada si la función no tiene asientos disponibles.
- No se puede vender el mismo asiento dos veces en la misma función.
- No se puede crear un cliente con nombre duplicado.
- Entradas de texto vacías son rechazadas con mensaje de advertencia.
- Números fuera de rango son rechazados solicitando un reintento.

---

## 🎁 Funcionalidades bonus

- **Tipos de entrada** con precios diferenciados:
  - Normal: $5.000
  - Estudiante: $3.500
- **Reporte de ventas** con recaudación por función y total general.
- **Mapa de clientes** (`Map`) para búsqueda en O(1) por nombre.
- **Datos iniciales** precargados (3 películas y 3 funciones de ejemplo).

---

## 👤 Autor

Proyecto desarrollado como challenger de **Programación Orientada a Objetos en Java**.