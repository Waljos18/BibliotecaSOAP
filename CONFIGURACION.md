# Guía de Configuración Rápida

## 1. Configuración de Base de Datos

### Crear Base de Datos
```bash
mysql -u root -p
```

Luego ejecutar:
```sql
source database/biblioteca.sql
```

O copiar y pegar el contenido del archivo `database/biblioteca.sql` en MySQL Workbench.

### Actualizar Credenciales

Editar `src/main/java/com/idat/dao/DatabaseConnection.java`:

```java
config.setUsername("TU_USUARIO");      // Cambiar por tu usuario MySQL
config.setPassword("TU_PASSWORD");     // Cambiar por tu contraseña MySQL
```

## 2. Configuración del Proyecto en Eclipse

### Pasos:

1. **Importar Proyecto Maven**
   - File → Import → Maven → Existing Maven Projects
   - Seleccionar la carpeta del proyecto
   - Finish

2. **Actualizar Proyecto Maven**
   - Click derecho en el proyecto → Maven → Update Project
   - Seleccionar "Force Update of Snapshots/Releases"
   - OK

3. **Configurar Tomcat**
   - Window → Preferences → Server → Runtime Environments
   - Add → Apache Tomcat v9.0
   - Seleccionar la ubicación de Tomcat
   - Finish

4. **Desplegar Proyecto**
   - Click derecho en el proyecto → Run As → Run on Server
   - Seleccionar Tomcat
   - Finish

## 3. Verificar Instalación

### Verificar SOAP
Abrir en el navegador:
```
http://localhost:8080/BibliotecaSOAP-JAXWS/ws/biblioteca?wsdl
```

Debe mostrar el WSDL del servicio.

### Verificar REST
Abrir en el navegador o Postman:
```
GET http://localhost:8080/BibliotecaSOAP-JAXWS/api/auth/login
```

## 4. Pruebas Iniciales

### Prueba 1: Login REST
```bash
POST http://localhost:8080/BibliotecaSOAP-JAXWS/api/auth/login
Content-Type: application/json

{
  "email": "juan.perez@universidad.edu",
  "password": "password123"
}
```

### Prueba 2: Buscar Libro SOAP
Usar Postman con el request SOAP (ver POSTMAN_SOAP_REQUESTS.md)

### Prueba 3: Listar Libros REST
```bash
GET http://localhost:8080/BibliotecaSOAP-JAXWS/api/libros
Authorization: Bearer {token_obtenido_en_prueba_1}
```

## 5. Solución de Problemas Comunes

### Error: "ClassNotFoundException"
- Verificar que todas las dependencias Maven se descargaron
- Maven → Update Project → Force Update

### Error: "Cannot connect to database"
- Verificar que MySQL esté ejecutándose
- Verificar credenciales en DatabaseConnection.java
- Verificar que la base de datos exista

### Error: "404 Not Found" en REST
- Verificar que la URL incluya `/api/`
- Verificar que RestApplication esté configurado correctamente

### Error: "401 Unauthorized"
- Verificar que el token JWT sea válido
- Hacer login nuevamente

## 6. Estructura de URLs

- **SOAP**: `http://localhost:8080/BibliotecaSOAP-JAXWS/ws/biblioteca`
- **REST**: `http://localhost:8080/BibliotecaSOAP-JAXWS/api/...`
- **WSDL**: `http://localhost:8080/BibliotecaSOAP-JAXWS/ws/biblioteca?wsdl`

## 7. Variables de Entorno (Opcional)

Para facilitar el cambio de configuración, puedes crear un archivo de propiedades:

Crear `src/main/resources/config.properties`:
```properties
db.url=jdbc:mysql://localhost:3306/biblioteca_db
db.username=root
db.password=root
jwt.secret=MiClaveSecretaParaJWTBibliotecaUniversitaria2024Segura
jwt.expiration=86400000
```

Luego modificar `DatabaseConnection.java` para leer estas propiedades.

