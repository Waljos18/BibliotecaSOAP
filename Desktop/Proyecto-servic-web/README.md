# Sistema de Gestión de Biblioteca Universitaria

Sistema completo para gestionar libros, usuarios, préstamos y reservas en una biblioteca universitaria. Implementa servicios SOAP (Axis2 + JAX-WS) y API RESTful (Spring Boot + CXF) con seguridad integrada.

## 🏗️ Arquitectura

El sistema sigue una arquitectura en capas con el siguiente flujo de datos:

```
Cliente (Postman/SoapUI) 
   → REST (Spring Boot + CXF) 
      → SOAP (Axis2 + JAX-WS) 
         → Base de datos (MySQL)
```

## 📋 Componentes

### Módulo SOAP (ClienteWS)
- **Tecnología**: Axis2 + JAX-WS
- **Servicio**: `BibliotecaSOAP`
- **Operaciones**:
  - `registrarUsuario`: Registra un nuevo usuario en el sistema
  - `buscarLibro`: Busca libros por título, autor o ISBN
  - `realizarPrestamo`: Realiza un préstamo de libro a un usuario

### Módulo RESTful API
- **Tecnología**: JAX-RS (Jersey/CXF) + Spring Boot
- **Interfaces**: `LibroService`, `UsuarioService`, `PrestamoService`
- **Controladores REST**: 
  - `LibroRestController`
  - `UsuarioRestController`
  - `PrestamoRestController`
  - `AuthController` (autenticación JWT)

### Seguridad
- **SOAP**: WS-Security con Axis2
- **REST**: Spring Security + JWT (JSON Web Tokens)
- **Autenticación**: Básica para SOAP, JWT para REST

### Base de Datos
- **Motor**: MySQL
- **ORM**: JPA/Hibernate
- **Esquema**: Ver `src/main/resources/sql/schema.sql`

## 🚀 Requisitos Previos

- Java 11 o superior
- Maven 3.6+
- MySQL 8.0+
- IDE (Eclipse/IntelliJ IDEA) con soporte para Maven

## 📦 Instalación

### 1. Clonar o descargar el proyecto

```bash
cd Proyecto-servic-web
```

### 2. Configurar la base de datos

1. Crear la base de datos MySQL:
```sql
CREATE DATABASE biblioteca_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. Ejecutar el script de esquema:
```bash
mysql -u root -p biblioteca_db < src/main/resources/sql/schema.sql
```

### 3. Configurar las credenciales de base de datos

Editar `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/biblioteca_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

### 4. Compilar el proyecto

```bash
mvn clean install
```

### 5. Ejecutar la aplicación

```bash
mvn spring-boot:run
```

O desde el IDE, ejecutar la clase `BibliotecaApplication`.

## 🌐 Endpoints

### SOAP

- **WSDL**: `http://localhost:8080/biblioteca/soap/BibliotecaSOAP?wsdl`
- **Endpoint**: `http://localhost:8080/biblioteca/soap/BibliotecaSOAP`

### REST API

Base URL: `http://localhost:8080/biblioteca/api`

#### Autenticación
- `POST /api/auth/login` - Autenticación y obtención de token JWT

#### Libros
- `GET /api/libros` - Obtener todos los libros
- `GET /api/libros/{id}` - Obtener libro por ID
- `GET /api/libros/isbn/{isbn}` - Obtener libro por ISBN
- `GET /api/libros/buscar?termino={termino}` - Buscar libros
- `GET /api/libros/disponibles` - Obtener libros disponibles
- `POST /api/libros` - Crear nuevo libro
- `PUT /api/libros/{id}` - Actualizar libro
- `DELETE /api/libros/{id}` - Eliminar libro

#### Usuarios
- `GET /api/usuarios` - Obtener todos los usuarios
- `GET /api/usuarios/{id}` - Obtener usuario por ID
- `GET /api/usuarios/identificacion/{numero}` - Obtener usuario por identificación
- `GET /api/usuarios/email/{email}` - Obtener usuario por email
- `POST /api/usuarios/registrar` - Registrar nuevo usuario
- `PUT /api/usuarios/{id}` - Actualizar usuario
- `DELETE /api/usuarios/{id}` - Eliminar usuario

#### Préstamos
- `GET /api/prestamos` - Obtener todos los préstamos
- `GET /api/prestamos/{id}` - Obtener préstamo por ID
- `GET /api/prestamos/usuario/{idUsuario}` - Obtener préstamos de un usuario
- `GET /api/prestamos/usuario/{idUsuario}/activos` - Obtener préstamos activos de un usuario
- `GET /api/prestamos/vencidos` - Obtener préstamos vencidos
- `POST /api/prestamos/realizar?idUsuario={id}&idLibro={id}&diasPrestamo={dias}` - Realizar préstamo
- `PUT /api/prestamos/{id}/devolver` - Devolver libro

## 🔐 Autenticación

### REST API (JWT)

1. Obtener token:
```bash
POST /api/auth/login
Content-Type: application/json

{
  "username": "jperez",
  "password": "password123"
}
```

2. Usar el token en peticiones:
```
Authorization: Bearer {token}
```

### SOAP (WS-Security)

Los servicios SOAP requieren autenticación básica configurada en el cliente SOAP.

## 🧪 Pruebas

### SoapUI / Postman

1. **Importar WSDL**: 
   - URL: `http://localhost:8080/biblioteca/soap/BibliotecaSOAP?wsdl`
   - Crear proyecto en SoapUI o importar en Postman

2. **Colección Postman**: 
   - Ver archivo `postman/Biblioteca_API.postman_collection.json`
   - Importar en Postman para pruebas REST

### Usuarios de Prueba

- Username: `jperez`, Password: `password123` (Estudiante)
- Username: `mgarcia`, Password: `password123` (Profesor)
- Username: `crodriguez`, Password: `password123` (Administrativo)

## 📁 Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/biblioteca/
│   │   ├── model/              # Entidades JPA
│   │   ├── repository/         # Repositorios JPA
│   │   ├── service/            # Interfaces de servicios
│   │   │   └── impl/           # Implementaciones de servicios
│   │   ├── soap/               # Servicios SOAP
│   │   │   ├── dto/            # DTOs para SOAP
│   │   │   └── impl/           # Implementación SOAP
│   │   ├── rest/               # Controladores REST
│   │   │   └── controller/
│   │   ├── security/           # Configuración de seguridad
│   │   └── config/             # Configuraciones
│   └── resources/
│       ├── application.properties
│       └── sql/
│           └── schema.sql      # Script de base de datos
└── test/                       # Pruebas unitarias
```

## 📝 Documentación

- **Javadoc**: Generar con `mvn javadoc:javadoc`
- **WSDL**: Disponible en `/soap/BibliotecaSOAP?wsdl`
- **API REST**: Documentación en este README

## 🛠️ Tecnologías Utilizadas

- **Spring Boot 2.7.14**: Framework principal
- **Apache Axis2 1.8.2**: Servicios SOAP
- **Apache CXF 3.5.5**: Servicios REST (JAX-RS)
- **JAX-WS**: API para servicios web SOAP
- **JAX-RS**: API para servicios REST
- **Spring Security**: Seguridad y autenticación
- **JWT (jjwt 0.11.5)**: Tokens JWT
- **MySQL Connector**: Driver de base de datos
- **JPA/Hibernate**: ORM
- **Lombok**: Reducción de código boilerplate
- **Maven**: Gestión de dependencias

## 📄 Licencia

Este proyecto es de uso educativo.

## 👥 Autor

Sistema de Gestión de Biblioteca Universitaria - Proyecto de Servicios Web

## 🔧 Solución de Problemas

### Error de conexión a base de datos
- Verificar que MySQL esté ejecutándose
- Verificar credenciales en `application.properties`
- Verificar que la base de datos exista

### Error 401 Unauthorized en REST
- Verificar que el token JWT sea válido
- Verificar que el header `Authorization: Bearer {token}` esté presente

### WSDL no accesible
- Verificar que el servidor esté ejecutándose
- Verificar la URL: `http://localhost:8080/biblioteca/soap/BibliotecaSOAP?wsdl`

## 📞 Soporte

Para problemas o preguntas, revisar la documentación o los logs de la aplicación.

