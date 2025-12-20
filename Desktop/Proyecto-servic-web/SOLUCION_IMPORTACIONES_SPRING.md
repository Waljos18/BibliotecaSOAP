# Solución: Problemas con Importaciones de Spring Framework

## Problema

Las importaciones de Spring Framework no se resuelven correctamente en Eclipse, mostrando errores como:
- "The import org.springframework cannot be resolved"
- "Package org.springframework does not exist"

## Solución Paso a Paso

### Paso 1: Actualizar el Proyecto Maven

1. **Click derecho en el proyecto → Maven → Update Project...**
2. Marca las siguientes opciones:
   - ✅ **Force Update of Snapshots/Releases**
   - ✅ **Update project configuration from pom.xml**
   - ✅ **Refresh workspace automatically**
3. Haz clic en **OK**
4. Espera a que Maven descargue todas las dependencias

### Paso 2: Verificar las Dependencias en el Build Path

1. **Click derecho en el proyecto → Properties**
2. Ve a **Java Build Path → Libraries**
3. Verifica que aparezcan las siguientes librerías de Maven:
   - `Maven: org.springframework:spring-context:5.3.23`
   - `Maven: org.springframework:spring-web:5.3.23`
   - `Maven: org.springframework:spring-webmvc:5.3.23`
   - `Maven: org.springframework:spring-orm:5.3.23`
   - `Maven: org.springframework:spring-tx:5.3.23`
   - `Maven: org.springframework.data:spring-data-jpa:2.7.14`
   - `Maven: org.springframework.security:spring-security-web:5.7.5`
   - `Maven: org.springframework.security:spring-security-config:5.7.5`
   - `Maven: org.springframework.security:spring-security-core:5.7.5`

4. Si alguna librería tiene un ❌ (error):
   - Selecciónala y haz clic en **Remove**
   - Haz clic en **Apply and Close**
   - Vuelve a ejecutar **Maven → Update Project...**

### Paso 3: Limpiar y Reconstruir el Proyecto

1. **Click derecho en el proyecto → Clean...**
2. Selecciona tu proyecto
3. Haz clic en **OK**
4. **Click derecho en el proyecto → Build Project**

### Paso 4: Verificar el Repositorio Local de Maven

Si las dependencias aún no se resuelven:

1. Abre la carpeta del repositorio local de Maven:
   - Windows: `C:\Users\{Usuario}\.m2\repository\org\springframework`
2. Verifica que existan las carpetas:
   - `spring-context`
   - `spring-web`
   - `spring-webmvc`
   - `spring-orm`
   - `spring-tx`
   - `spring-aop`
   - `spring-beans`
   - `spring-core`

3. Si faltan dependencias, ejecuta desde la terminal:
   ```bash
   mvn dependency:resolve
   ```

### Paso 5: Refrescar el Workspace

1. **File → Refresh** (o presiona **F5**)
2. Espera a que Eclipse actualice el proyecto

### Paso 6: Verificar la Configuración de Java

1. **Click derecho en el proyecto → Properties**
2. **Java Build Path → Libraries**
3. Verifica que esté usando **JDK 1.8** (no JRE)
4. Si no está, agrega JDK 1.8:
   - Haz clic en **Add Library...**
   - Selecciona **JRE System Library**
   - Selecciona **Workspace default JRE (JDK 1.8)**
   - Haz clic en **Finish**

## Dependencias de Spring Framework Requeridas

El proyecto necesita las siguientes dependencias (ya están en el `pom.xml`):

### Spring Framework Core
- `spring-context` - Contexto de aplicación
- `spring-web` - Soporte web
- `spring-webmvc` - Spring MVC
- `spring-orm` - Integración ORM (JPA/Hibernate)
- `spring-tx` - Transacciones
- `spring-aop` - Programación orientada a aspectos
- `spring-beans` - Gestión de beans
- `spring-core` - Core de Spring

### Spring Data JPA
- `spring-data-jpa` - Repositorios JPA

### Spring Security
- `spring-security-web` - Seguridad web
- `spring-security-config` - Configuración de seguridad
- `spring-security-core` - Core de seguridad

## Solución Rápida (Si Nada Funciona)

### Opción 1: Reimportar el Proyecto

1. **Cierra Eclipse**
2. Elimina los archivos de configuración de Eclipse:
   - `.classpath`
   - `.project`
   - `.settings/` (carpeta completa)
3. **Abre Eclipse**
4. **File → Import → Maven → Existing Maven Projects**
5. Selecciona la carpeta del proyecto
6. Haz clic en **Finish**

### Opción 2: Forzar Descarga de Dependencias

1. Abre la terminal en la carpeta del proyecto
2. Ejecuta:
   ```bash
   mvn clean install -U
   ```
3. En Eclipse: **Maven → Update Project...**

### Opción 3: Verificar Configuración de Maven en Eclipse

1. **Window → Preferences → Maven**
2. Verifica que:
   - ✅ **Download repository index updates on startup** esté marcado
   - ✅ **Do not automatically update dependencies from remote repositories** esté desmarcado
3. Haz clic en **Apply and Close**
4. **Maven → Update Project...**

## Verificar que Funcionó

Después de seguir los pasos, verifica:

1. Abre cualquier archivo Java que use Spring
2. Las importaciones deberían aparecer sin errores
3. Ejemplo en `SecurityConfig.java`:
   ```java
   import org.springframework.context.annotation.Configuration; // ✅ Sin error
   import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity; // ✅ Sin error
   ```

## Errores Comunes y Soluciones

### Error: "Cannot resolve symbol 'Configuration'"

**Solución:**
- Verifica que `spring-context` esté en el Build Path
- Ejecuta **Maven → Update Project...**

### Error: "Cannot resolve symbol 'JpaRepository'"

**Solución:**
- Verifica que `spring-data-jpa` esté en el Build Path
- Ejecuta **Maven → Update Project...**

### Error: "Cannot resolve symbol 'WebSecurityConfigurerAdapter'"

**Solución:**
- Verifica que `spring-security-config` esté en el Build Path
- Ejecuta **Maven → Update Project...**

### Error: "The project cannot be built until build path errors are resolved"

**Solución:**
1. **Click derecho en el proyecto → Properties → Java Build Path**
2. Ve a la pestaña **Libraries**
3. Elimina cualquier referencia con ❌
4. **Maven → Update Project...**

## Comandos Útiles de Maven

Desde la terminal en la carpeta del proyecto:

```bash
# Limpiar y compilar
mvn clean compile

# Descargar todas las dependencias
mvn dependency:resolve

# Actualizar dependencias
mvn clean install -U

# Ver el árbol de dependencias
mvn dependency:tree
```

## Notas Importantes

- ✅ Asegúrate de estar usando **JDK 1.8** (no JRE)
- ✅ Verifica que Maven esté correctamente configurado en Eclipse
- ✅ Las dependencias deben descargarse en `.m2/repository`
- ✅ El proyecto debe tener la faceta **Dynamic Web Project** configurada

---

**Si el problema persiste**, comparte:
1. Los errores específicos que ves en Eclipse
2. Una captura de pantalla del **Java Build Path → Libraries**
3. El resultado de ejecutar `mvn dependency:tree` en la terminal

