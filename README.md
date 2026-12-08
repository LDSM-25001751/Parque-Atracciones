# Parque de Atracciones

API REST para la gestión de información y operaciones de un parque de
atracciones. El proyecto está desarrollado con Java y Spring Boot,
utiliza MySQL como sistema gestor de base de datos y accede a los datos
mediante `JdbcTemplate` y procedimientos almacenados.

## Tecnologías

  -----------------------------------------------------------------------
  Tecnología                          Versión / uso
  ----------------------------------- -----------------------------------
  Java                                25

  Spring Boot                         4.2.0

  MySQL                               8.0.47

  Maven                               Gestión de dependencias y
                                      construcción

  IntelliJ IDEA                       Entorno de desarrollo

  Spring Web MVC                      Creación de servicios REST

  Spring Validation                   Validación de datos

  Spring JDBC (`JdbcTemplate`)        Acceso a datos y ejecución de
                                      procedimientos almacenados

  MySQL Connector/J                   Conexión entre Java y MySQL

  Lombok                              Procesamiento de anotaciones
  -----------------------------------------------------------------------

## Funcionalidades generales

La API contiene módulos para administrar:

-   Personas, visitantes y empleados.
-   Cargos.
-   Atracciones.
-   Equipos y asignaciones de empleados a equipos.
-   Reportes y tipos de reporte.
-   Mantenimientos, detalles de mantenimiento y equipos asignados a
    mantenimientos.
-   Espectáculos, categorías de espectáculos, equipos de espectáculos y
    sus empleados.
-   Locales y productos asociados a locales.
-   Productos y categorías de productos.
-   Ventas, detalles de venta y métodos de pago.
-   Reseñas.

Las operaciones disponibles dependen del controlador de cada módulo.
Varios módulos contemplan baja lógica y reactivación de registros.

## Arquitectura del proyecto

El código Java se organiza en el paquete base
`com.utl.parque_atracciones`:

``` text
src/
└── main/
    ├── java/
    │   └── com/utl/parque_atracciones/
    │       ├── Controllers/
    │       ├── DTOs/
    │       ├── Exceptions/
    │       ├── Models/
    │       ├── Repositories/
    │       ├── Services/
    │       └── ParqueAtraccionesApplication.java
    └── resources/
        ├── application.properties
        ├── static/
        └── templates/
```

Responsabilidades principales:

-   **Controllers:** reciben las solicitudes HTTP y exponen los
    endpoints de la API.
-   **DTOs:** definen los datos de entrada o salida y permiten aplicar
    validaciones.
-   **Models:** representan las entidades y estructuras de datos
    utilizadas por la aplicación.
-   **Repositories:** ejecutan consultas y procedimientos almacenados
    mediante `JdbcTemplate`.
-   **Services:** concentran la lógica de negocio y coordinan las
    operaciones.
-   **Exceptions:** agrupan el manejo de excepciones de la aplicación.

## Base de datos

La base de datos se llama `parque_atracciones`. El archivo SQL de
instalación crea las tablas, relaciones, restricciones y procedimientos
almacenados requeridos por la aplicación.

La mayoría de las tablas administran el atributo `activo` para
representar bajas lógicas. En lugar de borrar físicamente un registro,
las operaciones de eliminación pueden marcarlo como inactivo. Algunos
módulos también cuentan con operaciones para reactivarlo.

**Importante:** el script SQL proporcionado contiene
`DROP DATABASE IF EXISTS parque_atracciones`. Al ejecutarlo se elimina
una base de datos previa con ese nombre y se crea nuevamente. Realiza
una copia de seguridad antes de ejecutarlo si ya tienes información que
necesitas conservar.

## Configuración

La conexión se configura en `src/main/resources/application.properties`:

``` properties
spring.datasource.url=jdbc:mysql://localhost:3306/parque_atracciones?useSSL=false&serverTimezone=UTC
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_CONTRASEÑA
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
```

Sustituye `TU_USUARIO` y `TU_CONTRASEÑA` por las credenciales locales de
MySQL. No publiques credenciales reales en repositorios compartidos.

## Ejecución

1.  Instala Java 25, Maven, MySQL 8.0.47 e IntelliJ IDEA.
2.  Crea la base de datos ejecutando el script SQL de instalación.
3.  Configura las credenciales de MySQL en `application.properties`.
4.  Abre el proyecto Maven en IntelliJ IDEA.
5.  Ejecuta la clase `ParqueAtraccionesApplication`.

Por defecto, Spring Boot inicia el servidor en:

``` text
http://localhost:8080
```

Los endpoints se encuentran organizados bajo rutas `/api/...`. Por
ejemplo, el controlador de atracciones utiliza `/api/atracciones` y el
de mantenimientos utiliza `/api/mantenimientos`.

Consulta [INSTALACION.md](INSTALACION.md) para obtener el procedimiento
detallado.

## Pruebas de la API

Puedes probar los endpoints con Postman o cualquier cliente HTTP:

-   `GET` para consultar recursos.
-   `POST` para registrar recursos.
-   `PUT` para actualizar recursos.
-   `PATCH` para operaciones parciales, como reactivar registros o
    cambiar estados cuando el endpoint lo permite.
-   `DELETE` para solicitar la eliminación lógica en los módulos que la
    implementan.

Revisa los controladores para conocer las rutas, parámetros y
estructuras JSON exactas de cada operación.

## Notas

-   La aplicación depende de que MySQL esté iniciado y que la base de
    datos y sus procedimientos almacenados estén instalados.
-   Los nombres y rutas de los endpoints deben consultarse en los
    controladores del código fuente.
-   El proyecto incluye dependencias de Spring Data JPA, pero los
    repositorios revisados realizan las operaciones de acceso a datos
    con `JdbcTemplate` y procedimientos almacenados.
