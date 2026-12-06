# EventYunks – Panel web (PlataformaEventos)

Aplicación web con Spring Boot y Thymeleaf para administrar EventYunks: el **administrador** gestiona organizadores, artistas, recintos y eventos, y el **organizador** crea sus eventos, asigna recintos, artistas y boletos, y consulta estadísticas.

El storefront para el usuario final (asistente) está en los repositorios `eventYunksAPI` (backend) y `eventYunksFrontend` (frontend).

## Requisitos previos

- Java 21 (JDK)
- MySQL 8 corriendo en `localhost:3306`
- Una cuenta gratuita de [Cloudinary](https://cloudinary.com) (se usa para guardar las imágenes de eventos, artistas y recintos)

No hace falta instalar Maven: el proyecto incluye el wrapper (`mvnw`).

## Configuración

Crea el archivo `src/main/resources/application.properties` (está en el `.gitignore`, no se sube al repositorio) con este contenido y reemplaza los valores:

```properties
spring.application.name=EventYunks

spring.datasource.url=jdbc:mysql://localhost:3306/eventyunks?createDatabaseIfNotExist=true&serverTimezone=UTC
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_CONTRASENIA

spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.sql.init.mode=always
spring.jpa.defer-datasource-initialization=true

cloudinary.cloud_name=TU_CLOUD_NAME
cloudinary.api_key=TU_API_KEY
cloudinary.api_secret=TU_API_SECRET

# Puerto distinto al de eventYunksAPI (8080) para poder correr los dos a la vez
server.port=8081
```

Las credenciales de Cloudinary salen de tu panel de Cloudinary (Dashboard). No hay que crear tablas ni datos a mano: al arrancar se crean las tablas y `data.sql` carga los datos de prueba.

## Ejecutar

```bash
./mvnw spring-boot:run
```

En Windows: `mvnw.cmd spring-boot:run`

Abre `http://localhost:8081` en el navegador (o `http://localhost:8080` si quitas `server.port`).

## Credenciales de prueba

Todos los usuarios de prueba tienen la contraseña `Prueba2026!`.

| Rol | Correo |
|---|---|
| Administrador | `admin@eventyunks.com` |
| Organizador | `produccionescentro@eventyunks.com` |

## Tecnologías

- Java 21
- Spring Boot 4.1.1 (Web MVC, Data JPA, Security, Thymeleaf, Validation)
- MySQL
- Cloudinary (almacenamiento de imágenes)
- Lombok
- Maven
- HTML y CSS

## Estructura del proyecto

```
src/main/java/com/example/EventYunks/
  controller/    Controladores de las pantallas (administrador, organizador, acceso)
  service/       Lógica de negocio
  repository/    Acceso a datos (Spring Data JPA)
  model/         Entidades JPA y enums
  dto/           Objetos para los formularios
  config/        Seguridad, sesión y configuración de Cloudinary
src/main/resources/
  templates/     Vistas Thymeleaf (paneles, formularios y catálogos)
  static/css/    Estilos
  data.sql       Datos de prueba
```
