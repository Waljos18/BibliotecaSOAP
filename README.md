# Sistema de Gestión de Biblioteca Universitaria

Sistema completo para gestionar libros, usuarios, préstamos y reservas en una biblioteca universitaria, implementando servicios SOAP y REST.

## Arquitectura

El sistema sigue el siguiente flujo de datos:

```
Cliente (Postman/Browser) 
   → REST API (JAX-RS/Jersey) 
      → Consume SOAP (JAX-WS) 
         → Base de datos (MySQL)
```

## Tecnologías Utilizadas

- **SOAP Web Service**: JAX-WS (Axis2)
- **RESTful API**: JAX-RS (Jersey)
- **Base de Datos**: MySQL 8.0+
- **Autenticación**: JWT (JSON Web Tokens)
- **Servidor**: Tomcat (embebido en Eclipse)
- **Build Tool**: Maven

## Estructura del Proyecto

```
BibliotecaSOAP-JAXWS/
├── src/main/java/com/idat/
│   ├── dao/              # Capa de acceso a datos
│   ├── model/            # Modelos de datos (Libro, Usuario, Prestamo, Reserva)
│   ├── rest/             # Controladores REST
│   ├── security/         # Autenticación JWT
│   ├── service/          # Interfaces de servicio
│   │   └── impl/         # Implementaciones de servicios
│   └── soap/             # Servicio SOAP y cliente
├── src/main/webapp/
│   └── WEB-INF/
│       ├── web.xml       # Configuración web
│       └── sun-jaxws.xml # Configuración JAX-WS
└── database/
    └── biblioteca.sql    # Script de base de datos
```

## Requisitos Previos

1. **Java JDK 8** o superior
2. **Maven 3.6+**
3. **MySQL 8.0+**
4. **Eclipse IDE** con plugins:
   - Maven Integration
   - Web Development Tools
   - Tomcat Server (embebido)

## Configuración de la Base de Datos

1. Crear la base de datos MySQL:
```sql
mysql -u root -p < database/biblioteca.sql
```

2. O ejecutar manualmente el script `database/biblioteca.sql`

3. **Importante**: Actualizar las credenciales de conexión en `src/main/java/com/idat/dao/DatabaseConnection.java`:
```java
config.setUsername("root");      // Tu usuario MySQL
config.setPassword("root");      // Tu contraseña MySQL
```

## Configuración del Proyecto

### 1. Importar en Eclipse

1. File → Import → Existing Maven Projects
2. Seleccionar la carpeta del proyecto
3. Eclipse descargará automáticamente las dependencias

### 2. Configurar Tomcat

1. Window → Preferences → Server → Runtime Environments
2. Add → Apache Tomcat (versión 9.0 o superior)
3. Seleccionar la ubicación de Tomcat

### 3. Desplegar el Proyecto

1. Click derecho en el proyecto → Run As → Run on Server
2. Seleccionar Tomcat
3. El proyecto se desplegará en: `http://localhost:8080/BibliotecaSOAP-JAXWS`

## Endpoints SOAP

**URL Base**: `http://localhost:8080/BibliotecaSOAP-JAXWS/ws/biblioteca`
**WSDL**: `http://localhost:8080/BibliotecaSOAP-JAXWS/ws/biblioteca?wsdl`

### Operaciones Disponibles

1. **registrarUsuario**: Registra un nuevo usuario en el sistema
2. **buscarLibro**: Busca un libro por su código
3. **listarLibros**: Lista todos los libros disponibles
4. **realizarPrestamo**: Realiza un préstamo de libro

Ver `POSTMAN_SOAP_REQUESTS.md` para ejemplos de requests SOAP.

## Endpoints REST

**URL Base**: `http://localhost:8080/BibliotecaSOAP-JAXWS/api`

### Autenticación (Público)

#### POST `/api/auth/login`
Inicia sesión y obtiene un token JWT.

**Request Body**:
```json
{
  "email": "juan.perez@universidad.edu",
  "password": "password123"
}
```

**Response**:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "email": "juan.perez@universidad.edu",
  "tipoUsuario": "ESTUDIANTE",
  "codigo": 20210001
}
```

#### POST `/api/auth/register`
Registra un nuevo usuario.

**Request Body**:
```json
{
  "codigo": 20210005,
  "nombre": "Pedro",
  "apellido": "González",
  "email": "pedro.gonzalez@universidad.edu",
  "tipoUsuario": "ESTUDIANTE",
  "password": "password123"
}
```

### Libros (Requiere Autenticación)

#### GET `/api/libros/{codigo}`
Obtiene información de un libro por su código.

**Headers**: `Authorization: Bearer {token}`

#### GET `/api/libros`
Lista todos los libros disponibles.

**Headers**: `Authorization: Bearer {token}`

### Usuarios (Requiere Autenticación)

#### POST `/api/usuarios`
Registra un nuevo usuario (consume servicio SOAP).

**Headers**: `Authorization: Bearer {token}`

#### GET `/api/usuarios/{codigo}`
Obtiene información de un usuario.

**Headers**: `Authorization: Bearer {token}`

#### GET `/api/usuarios`
Lista todos los usuarios.

**Headers**: `Authorization: Bearer {token}`

### Préstamos (Requiere Autenticación)

#### POST `/api/prestamos`
Realiza un préstamo de libro (consume servicio SOAP).

**Headers**: `Authorization: Bearer {token}`

**Request Body**:
```json
{
  "codigoUsuario": 20210001,
  "codigoLibro": 1001
}
```

#### PUT `/api/prestamos/{id}/devolver`
Devuelve un préstamo.

**Headers**: `Authorization: Bearer {token}`

#### GET `/api/prestamos/usuario/{codigoUsuario}`
Lista los préstamos de un usuario.

**Headers**: `Authorization: Bearer {token}`

#### GET `/api/prestamos/activos`
Lista todos los préstamos activos.

**Headers**: `Authorization: Bearer {token}`

## Pruebas con Postman

### Pruebas SOAP

1. Importar la colección `BibliotecaSOAP.postman_collection.json`
2. O seguir las instrucciones en `POSTMAN_SOAP_REQUESTS.md`

### Pruebas REST

1. **Obtener Token**:
   - POST `http://localhost:8080/BibliotecaSOAP-JAXWS/api/auth/login`
   - Body: `{"email": "juan.perez@universidad.edu", "password": "password123"}`
   - Copiar el token de la respuesta

2. **Usar Token en Requests**:
   - Agregar header: `Authorization: Bearer {token}`
   - Ejemplo: GET `http://localhost:8080/BibliotecaSOAP-JAXWS/api/libros`

## Datos de Prueba

### Usuarios
- **Estudiante**: `juan.perez@universidad.edu` / `password123`
- **Profesor**: `carlos.garcia@universidad.edu` / `password123`
- **Administrador**: `ana.martinez@universidad.edu` / `admin123`

### Libros
- Código: `1001` - Introducción a la Programación
- Código: `1002` - Cálculo Diferencial
- Código: `1003` - Física Universitaria
- Código: `1004` - Química General

## Solución de Problemas

### Error: "Cliente SOAP no disponible"
- Verificar que el servicio SOAP esté desplegado
- Acceder a: `http://localhost:8080/BibliotecaSOAP-JAXWS/ws/biblioteca?wsdl`
- Debe mostrar el WSDL del servicio

### Error de conexión a MySQL
- Verificar que MySQL esté ejecutándose
- Verificar credenciales en `DatabaseConnection.java`
- Verificar que la base de datos `biblioteca_db` exista

### Error 401 Unauthorized en REST
- Verificar que el token JWT sea válido
- El token expira después de 24 horas
- Hacer login nuevamente para obtener un nuevo token

### Error 404 en endpoints REST
- Verificar que la URL base sea: `/api/...`
- Verificar que el servidor esté ejecutándose
- Verificar los logs del servidor

## Notas Importantes

1. **Seguridad**: En producción, cambiar la clave secreta de JWT en `JwtUtil.java`
2. **Passwords**: Los passwords están en texto plano. En producción, usar hash (BCrypt)
3. **Conexión DB**: Configurar pool de conexiones según necesidad
4. **Logging**: Implementar logging adecuado para producción

## Autor

Sistema desarrollado para gestión de biblioteca universitaria con SOAP y REST.

## Licencia

Este proyecto es de uso educativo.

