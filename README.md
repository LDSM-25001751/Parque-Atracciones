# Sistema de Gestión Integral — Parque de Atracciones

API REST desarrollada en Java con **Spring Boot** y **MySQL 8** para la administración operativa de un parque de atracciones. El sistema gestiona de manera modular el personal, visitantes, locales comerciales, inventario, punto de venta, atracciones, espectáculos, mantenimiento técnico, reportes de incidencias y reseñas.

---

## Información Académica

* **Institución:** Universidad Tecnológica de León (UTL)
* **Carrera:** Ingeniería en Tecnologías de la Información e Innovación Digital con TSU en Desarrollo de Software Multiplataforma
* **Materia:** Programación Orientada a Objetos
* **Docente:** Ricardo Alonso Medina
* **Grupo y Cuatrimestre:** LDSM41D — 4to Cuatrimestre
* **Fecha:** Diciembre 2026

### Integrantes del Equipo
* **Diego Herrera Ahedo**
* **Regina Estrada Guadarrama**
* **Nikolas Sterling Villabon Puentes**
* **Christopher Noe Duran Vargas**

---

## Arquitectura y Tecnologías

El proyecto implementa una **arquitectura en capas** bajo el paradigma de Programación Orientada a Objetos, delegando las validaciones críticas de negocio, integridad referencial y transacciones a **Procedimientos Almacenados (Stored Procedures)** en MySQL.

* **Lenguaje:** Java (Spring Boot)
* **Persistencia:** Spring Data JPA / JDBC / Stored Procedures
* **Base de Datos:** MySQL 8.0 (`utf8mb4_unicode_ci`)
* **Manejo de Errores:** Centralizado mediante `@RestControllerAdvice` (`GlobalExceptionHandler`), capturando excepciones de negocio (`ValidacionException`, `RecursoNoEncontradoException`) y errores SQL (`SQLSTATE '45000'`).

### Estructura del Proyecto

```text
src/
├── main/
│   ├── java/com/utl/parque_atracciones/
│   │   ├── Controllers/     # Endpoints REST (24 controladores por entidad)
│   │   ├── DTOs/            # Objetos de transferencia de datos (Request/Response)
│   │   ├── Exceptions/      # Manejo global de excepciones y validaciones
│   │   ├── Models/          # Entidades del dominio (22 modelos)
│   │   ├── Repositories/    # Comunicación con MySQL y llamadas a Stored Procedures
│   │   ├── Services/        # Lógica de negocio y orquestación
│   │   └── ParqueAtraccionesApplication.java
│   └── resources/
│       └── application.properties
└── test/                    # Pruebas unitarias y de contexto
```

---

## Módulos del Sistema

1. **Catálogos Base:** Cargos, Métodos de Pago, Categorías de Producto, Categorías de Espectáculo y Tipos de Reporte.
2. **Personas y Recursos Humanos:** Registro centralizado de `Persona`, perfiles de `Visitante` (con control de estatura en cm) y `Empleado` (con cargo, salario y asignación a locales o equipos).
3. **Comercio y Punto de Venta:** Gestión de `Locales` (`RESTAURANTE`, `TIENDA`, `SNACK`, `BEBIDAS`, `OTRO`), catálogo global de `Producto`, inventario y precios por sucursal (`LocalProducto`), así como `Venta` y `DetalleVenta` con control automático de stock y cálculo de totales.
4. **Atracciones y Mantenimiento:** Control de `Atraccion` (capacidad, estatura mínima y estado operativo), `Equipo` técnico, asignación de personal (`EquipoEmpleado`) y órdenes de `Mantenimiento` (`PREVENTIVO` y `CORRECTIVO`) con trazabilidad de costos (`DetalleMantenimiento`).
5. **Espectáculos:** Programación de eventos (`Espectaculo`), conformación de grupos (`EquipoEspectaculo`) y asignación de roles artísticos o técnicos (`EquipoEspectaculoEmpleado`).
6. **Incidencias y Calidad:** Levantamiento de `Reporte` por empleados sobre atracciones (vinculable a mantenimientos correctivos) y registro de `Resena` (calificación de 1 a 5 estrellas) por visitantes hacia atracciones o locales.

---

## Convenciones de Diseño

* **Eliminación Lógica:** Ningún registro se borra físicamente de la base de datos. Todas las tablas cuentan con una bandera `activo` (`TRUE`/`FALSE`), permitiendo dar de baja y reactivar registros sin perder el historial operativo.
* **Control Transaccional:** Operaciones críticas como agregar, modificar o cancelar detalles de venta ajustan el inventario (`local_producto.stock`) y recalculan el total de la venta dentro de transacciones atómicas en MySQL.
