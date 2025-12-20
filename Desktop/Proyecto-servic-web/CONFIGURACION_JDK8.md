# Configuración del Proyecto para JDK 8

Este proyecto ha sido configurado para trabajar con las siguientes herramientas:

- **Java Developer Kit (JDK) versión 8.x**
- **Eclipse IDE** (versión compatible con JDK 8)
- **Apache Tomcat 9.0.12**
- **JAX-WS / Metro** (para desarrollo de servicios web con SOAP)
- **SoapUI 5.5** (para pruebas de servicios web)

## Configuración Realizada

### 1. Java 8 (JDK 1.8)

El proyecto está configurado para usar Java 8:
- `maven.compiler.source=1.8`
- `maven.compiler.target=1.8`
- Compatible con JDK 8.x

### 2. Versiones de Dependencias Compatibles

- **Spring Framework**: 5.3.23 (compatible con Java 8)
- **Spring Security**: 5.7.5 (compatible con Java 8)
- **Apache CXF**: 3.5.5 (compatible con Java 8 y Tomcat 9.0.12)
- **Hibernate**: 5.6.14.Final (compatible con Java 8)
- **JAX-WS / Metro**: 2.3.5 (compatible con Java 8)
- **Axis2**: 1.8.2 (compatible con Java 8)

### 3. Apache Tomcat 9.0.12

El proyecto está configurado para desplegarse en Tomcat 9.0.12:
- Servlet API 4.0
- JSP API 2.2
- Compatible con Java 8

## Configuración en Eclipse para JDK 8

### Paso 1: Configurar JDK 8 en Eclipse

1. **Window → Preferences → Java → Installed JREs**
2. Si no aparece JDK 8:
   - Haz clic en **Add...**
   - Selecciona **Standard VM**
   - Haz clic en **Next**
   - En **JRE home**, navega a la carpeta de instalación de JDK 8
     - Ejemplo: `C:\Program Files\Java\jdk1.8.0_XXX`
   - En **JRE name**, escribe: `JDK 1.8`
   - Haz clic en **Finish**
3. Marca JDK 8 como predeterminado
4. Haz clic en **Apply and Close**

### Paso 2: Configurar el Proyecto para JDK 8

1. **Click derecho en el proyecto → Properties**
2. **Java Build Path → Libraries**
3. Elimina cualquier JRE que no sea Java 8
4. Si no aparece Java 8:
   - Haz clic en **Add Library...**
   - Selecciona **JRE System Library**
   - Selecciona **Workspace default JRE (JDK 1.8)**
   - Haz clic en **Finish**
5. **Java Compiler**
   - Verifica que **Compiler compliance level** sea **1.8**
   - Si no, cámbialo a **1.8**
6. **Project Facets**
   - Verifica que **Java** esté en versión **1.8**
7. Haz clic en **Apply and Close**

### Paso 3: Configurar Apache Tomcat 9.0.12

1. **Window → Show View → Servers**
2. Click derecho en el área de servidores → **New → Server**
3. Selecciona **Apache → Tomcat v9.0 Server**
4. Haz clic en **Next**
5. En **Tomcat installation directory**, selecciona la ruta de Tomcat 9.0.12
   - Ejemplo: `C:\Program Files\Apache Software Foundation\Tomcat 9.0`
6. En **JRE**, selecciona **JDK 1.8** (NO uses JRE, usa JDK)
7. Haz clic en **Finish**

### Paso 4: Agregar el Proyecto al Servidor

1. En la pestaña **Servers**, click derecho en Tomcat 9.0 → **Add and Remove...**
2. Selecciona **sistema-gestion-biblioteca** de la lista izquierda
3. Haz clic en **Add >** para moverlo a la derecha
4. Haz clic en **Finish**

### Paso 5: Configurar Context Path

1. En la pestaña **Servers**, expande el servidor Tomcat
2. Click derecho en el proyecto → **Properties**
3. En **Web Project Settings**, verifica que **Context root** sea: `/biblioteca`
4. Haz clic en **OK**

## Verificar la Configuración

### Verificar Java 8

1. **Click derecho en el proyecto → Properties → Java Build Path**
2. Verifica que aparezca **JDK 1.8** o **JavaSE-1.8**
3. **Java Compiler** debe mostrar **1.8**

### Verificar Tomcat 9.0.12

1. En la pestaña **Servers**, el servidor debe mostrar **Apache Tomcat v9.0**
2. Click derecho en el servidor → **Properties**
3. Verifica que **Runtime JRE** sea **JDK 1.8**

## Ejecutar el Proyecto

### Opción 1: Ejecutar en el Servidor

1. En la pestaña **Servers**, click derecho en Tomcat 9.0 → **Start**
2. Espera a que el servidor inicie
3. El proyecto estará disponible en: `http://localhost:8080/biblioteca`

### Opción 2: Run on Server

1. **Click derecho en el proyecto → Run As → Run on Server...**
2. Selecciona **Tomcat v9.0 Server**
3. Haz clic en **Finish**

## Probar con SoapUI 5.5

### 1. Obtener el WSDL

1. Inicia el servidor Tomcat
2. Abre SoapUI 5.5
3. **File → New SOAP Project**
4. En **Initial WSDL**, ingresa:
   ```
   http://localhost:8080/biblioteca/soap/BibliotecaSOAP?wsdl
   ```
5. Haz clic en **OK**

### 2. Probar Operaciones SOAP

1. En SoapUI, expande el proyecto
2. Expande **BibliotecaSOAPService → BibliotecaSOAPPort**
3. Verás las operaciones disponibles:
   - `registrarUsuario`
   - `buscarLibro`
   - `realizarPrestamo`
4. Haz doble clic en una operación
5. Completa los parámetros en el panel derecho
6. Haz clic en el botón **Play (▶)** para ejecutar la petición

## Probar REST API con Postman

### 1. Autenticación

```
POST http://localhost:8080/biblioteca/api/auth/login
Content-Type: application/json

{
  "username": "jperez",
  "password": "password123"
}
```

### 2. Usar el Token JWT

En las siguientes peticiones, agrega el header:
```
Authorization: Bearer {token_recibido}
```

### 3. Endpoints REST Disponibles

- `GET /api/libros/buscar?termino=java`
- `GET /api/libros/{id}`
- `GET /api/prestamos/{id}`
- `POST /api/prestamos/realizar?idUsuario=1&idLibro=1&diasPrestamo=15`

## Solución de Problemas

### Error: "Unsupported major.minor version 52.0"

**Causa**: El proyecto fue compilado con Java 17 pero estás usando Java 8.

**Solución**:
1. **Click derecho en el proyecto → Maven → Update Project...**
2. Marca **Force Update of Snapshots/Releases**
3. Haz clic en **OK**
4. **Click derecho en el proyecto → Clean...**
5. **Click derecho en el proyecto → Build Project**

### Error: "The project cannot be built until build path errors are resolved"

**Solución**:
1. Verifica que JDK 8 esté configurado correctamente
2. **Click derecho en el proyecto → Properties → Java Build Path**
3. Elimina referencias a versiones incorrectas de Java
4. Agrega JDK 1.8 si no está presente

### Error: "Tomcat version X.X only supports J2EE 1.2, 1.3, 1.4, and Java EE 5, 6, 7, 8 Web modules"

**Solución**:
1. **Click derecho en el proyecto → Properties → Project Facets**
2. Verifica que **Dynamic Web Module** sea versión **4.0**
3. Si aparece un error, desmarca y vuelve a marcar
4. Haz clic en **Apply and Close**

### El proyecto no aparece en "Add and Remove"

**Solución**:
1. Verifica que **Project Facets** tenga marcado **Dynamic Web Project**
2. **Click derecho en el proyecto → Maven → Update Project...**
3. Marca **Force Update of Snapshots/Releases**
4. Haz clic en **OK**
5. **Click derecho en el proyecto → Refresh** (F5)

## Notas Importantes

- ✅ El proyecto está configurado para **Java 8 (JDK 1.8)**
- ✅ Compatible con **Tomcat 9.0.12**
- ✅ Usa **JAX-WS / Metro 2.3.5** para servicios SOAP
- ✅ Compatible con **SoapUI 5.5**
- ✅ Compatible con **Eclipse IDE** para Java 8

## Verificación Final

Antes de ejecutar, verifica:

1. ✅ JDK 8 está instalado y configurado en Eclipse
2. ✅ El proyecto usa Java 1.8 en todas las configuraciones
3. ✅ Tomcat 9.0.12 está configurado con JDK 8
4. ✅ El proyecto aparece en "Add and Remove" del servidor
5. ✅ MySQL está ejecutándose y la base de datos existe
6. ✅ Las credenciales de la base de datos son correctas

---

**¿Problemas?** Revisa los logs en la consola de Eclipse para ver mensajes de error específicos.

