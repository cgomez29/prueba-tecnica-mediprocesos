# prueba-tecnica-mediprocesos

## Teoría 
1. ¿Qué es un API REST y cómo se diferencia de SOAP ?
   Una API es un servicio basado en HTTP utilizada para comunicacion entre sistemas. La diferencia es que SOAP usa XML y es mas estricto. 

2. ¿Qué son y para que son útiles los hilos ? De un ejemplo.
   Nos permiten ejecutar tareas concurrentes como por ejemplo: atender múltiples usuario al mismo tiempo.

3. ¿Qué estructuras de datos se pueden utilizar para almacenar y manipular
colecciones de elementos en Java?
    List, Map, Arraylist, HashMap
1. ¿Para manejo de base de datos que herramienta se puede utilizar en Spring
boot ?
    Spring Data JPA - hibernate

1. ¿En qué se basa la autenticación por JWT y en que se diferencia de la
autenticación básica?
    Utiliza un token firmado que contiene información del usuario. por el contrario la autenticación basica envia usuario y password en cada peticón.
1. De forma general ¿Qué es y para qué sirven los pipeline en CI/CD?
    Definen escenarios de trabajo para automatizar la compilación, pruebas y despliegues, permitiendo entregar software de forma continua.

# Setup del Proyecto

## Backend API

### Tecnologías utilizadas

- Java 21
- Spring Boot 4.0.6
- Maven 3.9.15

---

### Configuración de base de datos

1. Ejecutar los scripts de base de datos en el siguiente orden:

```sql
DDL.sql
DML.sql
```

2. Configurar las credenciales y conexión de la base de datos en:

```bash
api/src/main/resources/application.yaml
```

---

### Ejecutar la API

Ubicarse en la carpeta `api` y ejecutar:

```bash
mvn spring-boot:run
```

La aplicación estará disponible en:

```text
http://localhost:8080
```

---

### Documentación de la API

#### Swagger UI

Una vez iniciada la aplicación, acceder a:

```text
http://localhost:8080/swagger-ui/index.html
```

#### JavaDoc

Generar la documentación:

```bash
mvn javadoc:javadoc
```

Abrir la documentación en macOS:

```bash
open target/site/apidocs/index.html
```

---

# Frontend

## Tecnologías utilizadas

- Angular CLI 21.2.12
- Node.js 25.9.0

---

## Instalación de dependencias

Ubicarse en la carpeta del frontend y ejecutar:

```bash
npm install
```

---

## Ejecutar aplicación

```bash
ng serve
```

La aplicación estará disponible en:

```text
http://localhost:4200
```


# Proyecto


![Login](./images/login.png)
![Empleados](./images/employee.png)