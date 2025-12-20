# Instrucciones de Instalación y Uso

## Pasos para Configurar el Proyecto

### 1. Requisitos Previos

Asegúrate de tener instalado:
- Java JDK 11 o superior
- Maven 3.6+
- MySQL 8.0+
- IDE (Eclipse/IntelliJ IDEA) o editor de texto

### 2. Configuración de Base de Datos

1. Inicia MySQL:
```bash
# Windows
net start MySQL80

# Linux/Mac
sudo systemctl start mysql
```

2. Crea la base de datos:
```sql
CREATE DATABASE biblioteca_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

3. Ejecuta el script SQL:
```bash
mysql -u root -p biblioteca_db < src/main/resources/sql/schema.sql
```

O desde MySQL Workbench, abre y ejecuta el archivo `src/main/resources/sql/schema.sql`.

### 3. Configuración de Credenciales

Edita el archivo `src/main/resources/application.properties`:

```properties
spring.datasource.username=tu_usuario_mysql
spring.datasource.password=tu_contraseña_mysql
```

### 4. Compilación del Proyecto

Desde la línea de comandos:
```bash
mvn clean install
```

Desde el IDE:
- Eclipse: Click derecho en el proyecto → Run As → Maven install
- IntelliJ: Abrir Maven panel → Lifecycle → install

### 5. Ejecución

#### Opción A: Desde línea de comandos
```bash
mvn spring-boot:run
```

#### Opción B: Desde el IDE
- Ejecutar la clase `BibliotecaApplication`
- O crear una configuración de ejecución para Spring Boot

### 6. Verificar que Funciona

1. **Verificar WSDL SOAP**:
   - Abre en el navegador: `http://localhost:8080/biblioteca/soap/BibliotecaSOAP?wsdl`
   - Deberías ver el XML del WSDL

2. **Probar endpoint REST**:
   - Primero autentícate: `POST http://localhost:8080/biblioteca/api/auth/login`
   - Body: `{"username": "jperez", "password": "password123"}`
   - Obtendrás un token JWT

3. **Usar el token**:
   - En las siguientes peticiones, agrega el header:
   - `Authorization: Bearer {tu_token}`

## Pruebas con Postman

1. Importa la colección:
   - Abre Postman
   - File → Import
   - Selecciona `postman/Biblioteca_API.postman_collection.json`

2. Configura variables:
   - Crea un environment en Postman
   - Variable `base_url`: `http://localhost:8080/biblioteca`
   - Variable `jwt_token`: (se llenará automáticamente después del login)

3. Ejecuta las peticiones:
   - Primero ejecuta "Login" para obtener el token
   - Luego prueba los demás endpoints

## Pruebas con SoapUI

1. Crear nuevo proyecto SOAP:
   - File → New SOAP Project
   - WSDL: `http://localhost:8080/biblioteca/soap/BibliotecaSOAP?wsdl`

2. Probar operaciones:
   - `registrarUsuario`
   - `buscarLibro`
   - `realizarPrestamo`

## Solución de Problemas Comunes

### Error: "Cannot connect to database"
- Verifica que MySQL esté ejecutándose
- Verifica las credenciales en `application.properties`
- Verifica que la base de datos exista

### Error: "Port 8080 already in use"
- Cambia el puerto en `application.properties`: `server.port=8081`
- O detén el proceso que usa el puerto 8080

### Error: "ClassNotFoundException"
- Ejecuta `mvn clean install` nuevamente
- Verifica que todas las dependencias se descargaron correctamente

### Error 401 en REST API
- Verifica que hayas hecho login primero
- Verifica que el token JWT esté en el header `Authorization: Bearer {token}`
- Verifica que el token no haya expirado (24 horas por defecto)

### WSDL no accesible
- Verifica que la aplicación esté ejecutándose
- Verifica la URL completa: `http://localhost:8080/biblioteca/soap/BibliotecaSOAP?wsdl`
- Verifica que no haya errores en los logs de la aplicación

## Usuarios de Prueba

El script SQL crea 3 usuarios de prueba:

1. **Estudiante**:
   - Username: `jperez`
   - Password: `password123`

2. **Profesor**:
   - Username: `mgarcia`
   - Password: `password123`

3. **Administrativo**:
   - Username: `crodriguez`
   - Password: `password123`

## Estructura de Respuestas

### Respuesta de Login (JWT)
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "usuario": {
    "id": 1,
    "username": "jperez",
    "nombre": "Juan Pérez",
    "email": "juan.perez@universidad.edu",
    "tipoUsuario": "ESTUDIANTE"
  }
}
```

### Respuesta de Libro
```json
{
  "idLibro": 1,
  "isbn": "978-0-123456-78-9",
  "titulo": "Introducción a la Programación",
  "autor": "John Smith",
  "editorial": "Editorial Técnica",
  "anioPublicacion": 2020,
  "categoria": "Tecnología",
  "ejemplaresDisponibles": 5,
  "ejemplaresTotales": 10,
  "estado": "DISPONIBLE"
}
```

## Notas Importantes

- El token JWT expira después de 24 horas (configurable en `application.properties`)
- Los servicios SOAP no requieren autenticación JWT (pueden usar WS-Security)
- Los servicios REST requieren autenticación JWT excepto `/api/auth/**`
- La base de datos se crea automáticamente si `spring.jpa.hibernate.ddl-auto=update`

