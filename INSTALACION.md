# Guía de Instalación y Configuración

Sigue estos pasos para desplegar la base de datos y ejecutar el servidor backend del sistema **Parque de Atracciones** en un entorno local.

---

## 1. Prerrequisitos

Asegúrate de contar con las siguientes herramientas instaladas en tu equipo:

* **Java Development Kit (JDK):** Versión 17 o superior.
* **Apache Maven:** Versión 3.8+ (o utilizar el wrapper `./mvnw` incluido en la raíz del proyecto).
* **MySQL Server:** Versión 8.0 o superior.
* **Cliente SQL / IDE:** MySQL Workbench, DBeaver, IntelliJ IDEA, Eclipse o VS Code.

---

## 2. Configuración de la Base de Datos

El sistema utiliza una base de datos llamada `parque_atracciones` con 22 tablas y más de 90 procedimientos almacenados.

1. Inicia tu servicio de **MySQL 8**.
2. Abre tu cliente SQL (MySQL Workbench o consola de MySQL) y ejecuta el script SQL completo del proyecto (esquema de tablas y procedimientos almacenados).
3. Verifica que se haya creado correctamente la base de datos ejecutando:

```sql
USE parque_atracciones;
SHOW TABLES;
SHOW PROCEDURE STATUS WHERE Db = 'parque_atracciones';
```

> **Nota:** El script incluye la instrucción `DROP DATABASE IF EXISTS parque_atracciones;`, por lo que creará la estructura limpia desde cero.

---

## 3. Configuración de Conexión en Spring Boot

1. Ubica el archivo `src/main/resources/application.properties` en el proyecto.
2. Verifica o ajusta las credenciales de acceso a tu servidor local de MySQL:

```properties
spring.application.name=parque_atracciones

# Configuración de conexión a MySQL 8
spring.datasource.url=jdbc:mysql://localhost:3306/parque_atracciones?useSSL=false&serverTimezone=America/Mexico_City&allowPublicKeyRetrieval=true
spring.datasource.username=TU_USUARIO_MYSQL
spring.datasource.password=TU_CONTRASEÑA_MYSQL
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Puerto del servidor (por defecto 8080)
server.port=8080
```

---

## 4. Compilación y Ejecución del Proyecto

Abre una terminal en la carpeta raíz del proyecto (`parque_atracciones/`) y ejecuta los siguientes comandos:

### Opción A: Usando Maven Wrapper (Recomendado)

* **En Windows (CMD / PowerShell):**
  ```cmd
  mvnw.cmd clean install
  mvnw.cmd spring-boot:run
  ```

* **En Linux / macOS:**
  ```bash
  ./mvnw clean install
  ./mvnw spring-boot:run
  ```

### Opción B: Desde un IDE (IntelliJ IDEA / Eclipse / VS Code)

1. Importa la carpeta `parque_atracciones` como un proyecto **Maven**.
2. Espera a que se descarguen las dependencias.
3. Localiza la clase principal `src/main/java/com/utl/parque_atracciones/ParqueAtraccionesApplication.java`.
4. Haz clic derecho y selecciona **Run 'ParqueAtraccionesApplication'**.

---

## 5. Verificación del Despliegue

Una vez iniciada la aplicación, verás en la consola un mensaje indicando que Tomcat ha iniciado en el puerto `8080`. Puedes comprobar que la API responde haciendo una petición `GET` desde tu navegador o Postman a cualquiera de los catálogos, por ejemplo:

```http
GET http://localhost:8080/api/atracciones
```

*(Si no hay registros aún, devolverá una lista vacía `[]` con código de estado `200 OK`).*
