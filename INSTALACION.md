# Instalación y configuración

Este documento describe cómo preparar el entorno local, instalar la base
de datos y ejecutar la API REST del proyecto Parque de Atracciones.

## 1. Requisitos previos

Instala las siguientes herramientas:

  -----------------------------------------------------------------------
  Herramienta                         Versión
  ----------------------------------- -----------------------------------
  Java JDK                            25

  Spring Boot                         4.2.0 (definido en `pom.xml`)

  MySQL Server                        8.0.47

  IntelliJ IDEA                       Versión compatible con Java 25 y
                                      Maven

  Maven                               Utilizado por el proyecto para
                                      resolver dependencias y ejecutar la
                                      aplicación

  MySQL Workbench                     Recomendado para administrar la
                                      base de datos
  -----------------------------------------------------------------------

Verifica la instalación de Java desde una terminal:

``` bash
java -version
```

Verifica Maven:

``` bash
mvn -version
```

Asegúrate de que MySQL Server esté iniciado antes de continuar.

## 2. Obtener el proyecto

1.  Descarga o clona el repositorio del proyecto.
2.  Descomprime el proyecto si lo recibiste como archivo ZIP.
3.  Abre IntelliJ IDEA.
4.  Selecciona **Open** y elige la carpeta raíz que contiene el archivo
    `pom.xml`.
5.  Espera a que IntelliJ IDEA importe el proyecto y Maven descargue las
    dependencias.

> El archivo `src.zip` entregado para la elaboración de esta
> documentación contiene el directorio `src`, pero no incluye `pom.xml`.
> Para abrir y ejecutar el proyecto como proyecto Maven, coloca el
> `pom.xml` proporcionado en la carpeta raíz del proyecto, junto a
> `src`.

## 3. Crear la base de datos

El archivo SQL de instalación es:

``` text
parque_atracciones_versionfinal.sql
```

Puedes ejecutarlo desde MySQL Workbench:

1.  Abre MySQL Workbench e inicia sesión en tu servidor local.
2.  Selecciona **File \> Open SQL Script**.
3.  Busca y abre `parque_atracciones_versionfinal.sql`.
4.  Revisa que el script corresponda a la versión que deseas instalar.
5.  Ejecuta el script completo.
6.  Actualiza el panel **Schemas** y comprueba que aparezca
    `parque_atracciones`.

### Advertencia importante sobre los datos existentes

El script contiene al inicio:

``` sql
DROP DATABASE IF EXISTS parque_atracciones;
```

Esta instrucción elimina la base de datos `parque_atracciones` si ya
existe y después la crea nuevamente. Se perderán los datos que
estuvieran almacenados en esa base de datos.

**Antes de ejecutarlo en un entorno con información importante, realiza
un respaldo.** Si no deseas reemplazar una base de datos existente, no
ejecutes el script tal como está: prepara primero una versión de
instalación que no elimine la base de datos y que sea compatible con el
esquema actual.

## 4. Configurar la conexión a MySQL

Abre el archivo:

``` text
src/main/resources/application.properties
```

Configura las propiedades de conexión:

``` properties
spring.application.name=parque_atracciones

spring.datasource.url=jdbc:mysql://localhost:3306/parque_atracciones?useSSL=false&serverTimezone=UTC
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_CONTRASEÑA
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

spring.session.jdbc.initialize-schema=always
```

Reemplaza:

-   `TU_USUARIO`: usuario de MySQL con permisos sobre la base de datos.
-   `TU_CONTRASEÑA`: contraseña correspondiente.

Guarda el archivo y evita compartir credenciales reales en capturas,
repositorios públicos o documentación.

## 5. Cargar dependencias Maven

En IntelliJ IDEA:

1.  Abre el panel **Maven**.
2.  Selecciona **Reload All Maven Projects**.
3.  Espera a que termine la descarga de dependencias.

El `pom.xml` define Java 25 y Spring Boot 4.2.0, además de las
dependencias de Spring Data JPA, Validation, Web MVC, MySQL Connector/J
y Lombok.

## 6. Ejecutar la aplicación

1.  En IntelliJ IDEA, abre:

``` text
src/main/java/com/utl/parque_atracciones/ParqueAtraccionesApplication.java
```

2.  Ejecuta el método `main` mediante el botón **Run**.
3.  Revisa la consola de IntelliJ IDEA.
4.  Comprueba que Spring Boot haya iniciado sin errores de conexión o de
    carga de contexto.

La dirección local predeterminada es:

``` text
http://localhost:8080
```

No se observó una propiedad `server.port` en el archivo
`application.properties` proporcionado, por lo que se utiliza el puerto
predeterminado de Spring Boot.

## 7. Probar los endpoints

Abre Postman y crea una solicitud HTTP hacia el endpoint que deseas
probar. Los controladores definen las rutas bajo `/api`.

Ejemplos de rutas identificadas en el código:

  Módulo                      Ruta base
  --------------------------- -------------------------------
  Atracciones                 `/api/atracciones`
  Mantenimientos              `/api/mantenimientos`
  Detalles de mantenimiento   `/api/detalles-mantenimiento`
  Equipos                     `/api/equipos`
  Reportes                    `/api/reportes`
  Personas                    `/api/personas`
  Empleados                   `/api/empleados`
  Visitantes                  `/api/visitantes`
  Productos                   `/api/productos`
  Ventas                      `/api/ventas`

Ejemplo de consulta:

``` http
GET http://localhost:8080/api/atracciones
```

Para las solicitudes `POST` y `PUT`, selecciona **Body \> raw \> JSON**
y envía los campos que solicita el DTO correspondiente. Consulta cada
controlador y DTO para conocer el formato exacto.

## 8. Solución de problemas comunes

### Error de conexión con MySQL

Posibles causas:

-   El servicio de MySQL está detenido.
-   El puerto o nombre de la base de datos de la URL es incorrecto.
-   El usuario o la contraseña no son correctos.
-   El usuario no tiene permisos sobre `parque_atracciones`.

Verifica que MySQL esté activo y que los datos de
`application.properties` sean correctos.

### No se encuentra la base de datos

Comprueba que ejecutaste el script SQL y que el esquema
`parque_atracciones` aparece en MySQL Workbench.

### No se encuentra un procedimiento almacenado

Los repositorios utilizan llamadas a procedimientos almacenados mediante
`JdbcTemplate`. Verifica que ejecutaste el script SQL completo y que el
procedimiento existe en el esquema correcto.

### Maven no descarga las dependencias

Comprueba la conexión a Internet, la configuración de Maven y que
IntelliJ IDEA esté utilizando un JDK compatible. Después vuelve a cargar
los proyectos Maven.

### Error al iniciar por el puerto ocupado

Si otro proceso utiliza el puerto 8080, detén ese proceso o configura
otro puerto mediante la propiedad `server.port` en
`application.properties`.

## 9. Verificación final

Antes de considerar terminada la instalación, confirma que:

-   [ ] Java 25 está instalado.
-   [ ] MySQL 8.0.47 está iniciado.
-   [ ] La base de datos `parque_atracciones` existe.
-   [ ] Las tablas y procedimientos almacenados se crearon
    correctamente.
-   [ ] Las credenciales de MySQL están configuradas en
    `application.properties`.
-   [ ] Maven terminó de resolver las dependencias.
-   [ ] La clase `ParqueAtraccionesApplication` inicia sin errores.
-   [ ] La API responde en `http://localhost:8080`.
-   [ ] Se pudo realizar una solicitud de prueba desde Postman.
