# Guía para Ejecutar el Proyecto en Eclipse IDE

Esta guía te ayudará a configurar y ejecutar el proyecto **Sistema de Gestión de Biblioteca** en Eclipse IDE.

## Requisitos Previos

1. **Eclipse IDE for Enterprise Java and Web Developers** (versión 2021-09 o superior)
2. **Java JDK 17** instalado y configurado
3. **Maven** integrado en Eclipse (generalmente viene incluido)
4. **Apache Tomcat 9.x o 10.x** instalado
5. **MySQL 8.0+** en ejecución

## Paso 1: Importar el Proyecto en Eclipse

### Opción A: Importar Proyecto Maven Existente

1. Abre Eclipse IDE
2. Ve a **File → Import**
3. Selecciona **Maven → Existing Maven Projects**
4. Haz clic en **Next**
5. En **Root Directory**, navega a la carpeta del proyecto: `C:\Users\Usuario\Desktop\Proyecto-servic-web`
6. Asegúrate de que el proyecto aparezca seleccionado en la lista
7. Haz clic en **Finish**

### Opción B: Abrir Proyecto Existente

1. Abre Eclipse IDE
2. Ve a **File → Open Projects from File System**
3. Selecciona la carpeta del proyecto
4. Haz clic en **Finish**

## Paso 2: Configurar Java Build Path

1. Click derecho en el proyecto → **Properties**
2. Ve a **Java Build Path → Libraries**
3. Verifica que esté configurado **JavaSE-17** (o superior)
4. Si no, haz clic en **Modulepath** → **Add Library** → **JRE System Library** → Selecciona **JavaSE-17**
5. Haz clic en **Apply and Close**

## Paso 3: Configurar Project Facets

1. Click derecho en el proyecto → **Properties**
2. Ve a **Project Facets**
3. Asegúrate de que estén marcados:
   - ✅ **Java** (versión 17)
   - ✅ **Dynamic Web Project** (versión 4.0)
   - ✅ **JavaScript** (opcional)
4. Haz clic en **Apply and Close**

## Paso 4: Configurar Apache Tomcat en Eclipse

### 4.1. Agregar Servidor Tomcat

1. Ve a la pestaña **Servers** (si no la ves: **Window → Show View → Servers**)
2. Click derecho en el área de servidores → **New → Server**
3. Selecciona **Apache → Tomcat v9.0 Server** (o v10.0)
4. Haz clic en **Next**
5. En **Tomcat installation directory**, selecciona la ruta donde instalaste Tomcat
   - Ejemplo: `C:\Program Files\Apache Software Foundation\Tomcat 9.0`
6. Selecciona **Java 17** en **JRE**
7. Haz clic en **Finish**

### 4.2. Configurar el Proyecto en el Servidor

1. En la pestaña **Servers**, click derecho en el servidor Tomcat → **Add and Remove...**
2. Selecciona **sistema-gestion-biblioteca** en la lista de la izquierda
3. Haz clic en **Add >** para moverlo a la derecha
4. Haz clic en **Finish**

### 4.3. Configurar el Context Path

1. Click derecho en el servidor Tomcat → **Properties**
2. En **General**, verifica que el **Server name** sea correcto
3. Click derecho en el proyecto dentro del servidor → **Properties**
4. En **Web Project Settings**, verifica que el **Context root** sea: `/biblioteca`
5. Haz clic en **OK**

## Paso 5: Configurar la Base de Datos

1. Asegúrate de que MySQL esté ejecutándose
2. Crea la base de datos (si no existe):
   ```sql
   CREATE DATABASE biblioteca_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```
3. Verifica las credenciales en `src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=123456
   ```

## Paso 6: Actualizar Dependencias Maven

1. Click derecho en el proyecto → **Maven → Update Project...**
2. Marca **Force Update of Snapshots/Releases**
3. Haz clic en **OK**
4. Espera a que Maven descargue todas las dependencias

## Paso 7: Compilar el Proyecto

1. Click derecho en el proyecto → **Run As → Maven build...**
2. En **Goals**, escribe: `clean compile`
3. Haz clic en **Run**
4. Verifica que no haya errores en la consola

## Paso 8: Ejecutar el Proyecto

### Opción A: Ejecutar en el Servidor Tomcat

1. Asegúrate de que el proyecto esté agregado al servidor (Paso 4.2)
2. En la pestaña **Servers**, click derecho en el servidor Tomcat → **Start**
3. Espera a que el servidor inicie (verás mensajes en la consola)
4. El proyecto estará disponible en: `http://localhost:8080/biblioteca`

### Opción B: Ejecutar como Maven Build (Jetty)

1. Click derecho en el proyecto → **Run As → Maven build...**
2. En **Goals**, escribe: `jetty:run`
3. Haz clic en **Run**
4. El proyecto estará disponible en: `http://localhost:8080/biblioteca`

## Paso 9: Verificar que Funciona

### Probar REST API

1. Abre un navegador o Postman
2. Prueba el endpoint de autenticación:
   ```
   POST http://localhost:8080/biblioteca/api/auth/login
   Content-Type: application/json
   
   {
     "username": "jperez",
     "password": "password123"
   }
   ```
3. Deberías recibir un token JWT

### Probar SOAP

1. Abre un navegador
2. Ve a: `http://localhost:8080/biblioteca/soap/BibliotecaSOAP?wsdl`
3. Deberías ver el XML del WSDL

## Solución de Problemas Comunes

### Error: "The server cannot be found"

- Verifica que Tomcat esté instalado correctamente
- Asegúrate de que el puerto 8080 no esté en uso
- Revisa la configuración del servidor en Eclipse

### Error: "ClassNotFoundException" o "NoClassDefFoundError"

- Ejecuta **Maven → Update Project**
- Verifica que todas las dependencias se descargaron correctamente
- Revisa el **Java Build Path** en las propiedades del proyecto

### Error: "Cannot connect to database"

- Verifica que MySQL esté ejecutándose
- Revisa las credenciales en `application.properties`
- Asegúrate de que la base de datos `biblioteca_db` exista

### Error: "Context path not found"

- Verifica que el **Context root** esté configurado como `/biblioteca`
- Revisa la configuración en **Project Facets → Web Project Settings**

### Error de compilación con Java 17

- Verifica que Eclipse esté usando Java 17:
  - **Window → Preferences → Java → Installed JREs**
  - Asegúrate de que Java 17 esté seleccionado
- Verifica el **Java Build Path** del proyecto

### El proyecto no aparece como "Dynamic Web Project"

1. Click derecho en el proyecto → **Properties**
2. Ve a **Project Facets**
3. Marca **Dynamic Web Project**
4. Si no aparece, desmarca y vuelve a marcar
5. Haz clic en **Apply and Close**

## Configuración Adicional Recomendada

### Configurar Encoding UTF-8

1. **Window → Preferences → General → Workspace**
2. En **Text file encoding**, selecciona **UTF-8**
3. Click derecho en el proyecto → **Properties → Resource**
4. En **Text file encoding**, selecciona **UTF-8**

### Configurar Formato de Código

1. **Window → Preferences → Java → Code Style → Formatter**
2. Importa o crea un perfil de formato
3. Aplica el formato al proyecto

## Atajos Útiles en Eclipse

- **Ctrl + Shift + O**: Organizar imports
- **Ctrl + Shift + F**: Formatear código
- **Ctrl + Space**: Autocompletar
- **F5**: Refrescar proyecto
- **Ctrl + F11**: Ejecutar última configuración

## Notas Importantes

- El proyecto está configurado para ejecutarse en el puerto **8080**
- El contexto de la aplicación es `/biblioteca`
- Los endpoints REST están en `/api/*`
- Los endpoints SOAP están en `/soap/*`
- El proyecto usa **Spring Framework 5.3.23** (sin Spring Boot)

## Siguiente Paso

Una vez que el proyecto esté ejecutándose correctamente, puedes:
- Probar los endpoints REST con **Postman**
- Probar los servicios SOAP con **SOAP UI**
- Revisar los logs en la consola de Eclipse
- Depurar el código usando los breakpoints de Eclipse

---

**¿Problemas?** Revisa los logs en la consola de Eclipse para ver mensajes de error específicos.

