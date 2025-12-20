# Solución: Error "One or more listeners failed to start"

## Error Encontrado

```
GRAVE: One or more listeners failed to start. Full details will be found in the appropriate container log file
GRAVE: Falló en arranque del Contexto [/biblioteca] debido a errores previos
```

## Causas Comunes

Este error puede ocurrir por varias razones:

1. **Error en la inicialización del contexto de Spring**
2. **Problema con la conexión a la base de datos**
3. **Dependencias circulares en la configuración**
4. **Clases o beans no encontrados**
5. **Problema con Spring Security**

## Solución Paso a Paso

### Paso 1: Revisar los Logs Completos

**MUY IMPORTANTE:** El error real está en los logs anteriores. Busca en la consola de Eclipse mensajes que digan:
- `Exception`, `Error`, `Failed`, `Cannot`
- Busca especialmente errores relacionados con:
  - Base de datos / MySQL
  - Clases no encontradas
  - Beans no encontrados
  - Dependencias faltantes

### Paso 2: Verificar la Base de Datos

El error más común es que la base de datos no está disponible:

1. **Verifica que MySQL esté ejecutándose:**
   ```bash
   # Windows
   net start MySQL80
   
   # O verifica en los servicios
   services.msc
   ```

2. **Verifica que la base de datos exista:**
   ```sql
   SHOW DATABASES;
   -- Debe aparecer 'biblioteca_db'
   ```

3. **Verifica las credenciales en `application.properties`:**
   ```properties
   spring.datasource.username=root
   spring.datasource.password=123456
   ```

4. **Prueba la conexión manualmente:**
   ```sql
   mysql -u root -p123456 -e "USE biblioteca_db; SHOW TABLES;"
   ```

### Paso 3: Verificar las Dependencias

1. **Click derecho en el proyecto → Maven → Update Project...**
2. Marca:
   - ✅ **Force Update of Snapshots/Releases**
   - ✅ **Update project configuration from pom.xml**
3. Haz clic en **OK**
4. Espera a que termine

### Paso 4: Limpiar y Recompilar

1. **Click derecho en el proyecto → Clean...**
2. Selecciona tu proyecto
3. Haz clic en **OK**
4. **Click derecho en el proyecto → Build Project**

### Paso 5: Verificar la Configuración de Spring

Asegúrate de que `SpringConfig` tenga todas las configuraciones necesarias:

```java
@Configuration
@ComponentScan(basePackages = {
    "com.biblioteca.service",
    "com.biblioteca.repository",
    "com.biblioteca.security",
    "com.biblioteca.soap",
    "com.biblioteca.rest",
    "com.biblioteca.config"  // ← Debe estar incluido
})
@PropertySource("classpath:application.properties")
@EnableTransactionManagement
public class SpringConfig {
    // ...
}
```

### Paso 6: Reiniciar el Servidor Correctamente

1. **Detén el servidor completamente:**
   - Click derecho en el servidor → **Stop**
   - Espera a que se detenga completamente

2. **Limpia el servidor:**
   - Click derecho en el servidor → **Clean...**
   - Selecciona el servidor
   - Haz clic en **OK**

3. **Elimina el proyecto del servidor y vuelve a agregarlo:**
   - Click derecho en el servidor → **Add and Remove...**
   - Remueve el proyecto
   - Vuelve a agregarlo
   - Haz clic en **Finish**

4. **Inicia el servidor:**
   - Click derecho en el servidor → **Start**

## Soluciones Específicas por Tipo de Error

### Si el Error es de Base de Datos

**Síntomas:**
- `Communications link failure`
- `Access denied for user`
- `Unknown database 'biblioteca_db'`

**Solución:**
1. Verifica que MySQL esté ejecutándose
2. Crea la base de datos si no existe:
   ```sql
   CREATE DATABASE biblioteca_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```
3. Verifica las credenciales en `application.properties`

### Si el Error es de Clases No Encontradas

**Síntomas:**
- `ClassNotFoundException`
- `NoClassDefFoundError`

**Solución:**
1. **Maven → Update Project...**
2. Verifica que todas las dependencias estén en el Build Path
3. **Properties → Java Build Path → Libraries**
4. Verifica que no haya referencias con ❌

### Si el Error es de Beans No Encontrados

**Síntomas:**
- `NoSuchBeanDefinitionException`
- `BeanCreationException`

**Solución:**
1. Verifica que `@ComponentScan` incluya todos los paquetes necesarios
2. Verifica que las clases tengan las anotaciones correctas:
   - `@Service` para servicios
   - `@Repository` para repositorios
   - `@Component` para componentes
   - `@Configuration` para configuraciones

### Si el Error es de Spring Security

**Síntomas:**
- `FilterChainProxy` errors
- `SecurityContext` errors

**Solución:**
1. Verifica que `SecurityConfig` esté en el `@ComponentScan`
2. Verifica que `CustomUserDetailsService` esté anotado con `@Service`
3. Verifica que `JwtAuthenticationFilter` esté anotado con `@Component`

## Verificación de la Configuración

### 1. Verificar web.xml

El `web.xml` debe tener:

```xml
<context-param>
    <param-name>contextClass</param-name>
    <param-value>org.springframework.web.context.support.AnnotationConfigWebApplicationContext</param-value>
</context-param>
<context-param>
    <param-name>contextConfigLocation</param-name>
    <param-value>com.biblioteca.config.SpringConfig</param-value>
</context-param>

<listener>
    <listener-class>org.springframework.web.context.ContextLoaderListener</listener-class>
</listener>
```

### 2. Verificar que las Clases Estén Compiladas

1. Ve a `target/classes/com/biblioteca/`
2. Verifica que existan las clases compiladas:
   - `config/SpringConfig.class`
   - `config/SecurityConfig.class`
   - `config/SoapConfig.class`
   - etc.

### 3. Verificar el Classpath

1. **Properties → Java Build Path → Libraries**
2. Verifica que todas las dependencias estén presentes
3. No debe haber referencias con ❌

## Logs a Revisar

Busca en la consola de Eclipse estos mensajes específicos:

### Mensajes de Éxito:
```
INFO: Initializing Spring root WebApplicationContext
INFO: Root WebApplicationContext: initialization started
INFO: Root WebApplicationContext: initialization completed
```

### Mensajes de Error Comunes:
```
ERROR: Error creating bean with name '...'
ERROR: Cannot create bean with name '...'
ERROR: Failed to instantiate [...]
ERROR: Communications link failure
ERROR: Access denied for user
```

## Solución Rápida

Si nada funciona, intenta esto:

1. **Cierra Eclipse completamente**
2. **Elimina estos archivos/carpetas:**
   - `.classpath`
   - `.project`
   - `.settings/`
   - `target/`
3. **Abre Eclipse**
4. **File → Import → Maven → Existing Maven Projects**
5. **Selecciona la carpeta del proyecto**
6. **Haz clic en Finish**
7. **Maven → Update Project...**
8. **Configura el servidor nuevamente**
9. **Inicia el servidor**

## Verificación Final

Después de aplicar las soluciones, verifica:

1. ✅ El servidor inicia sin errores GRAVE
2. ✅ Los logs muestran "Root WebApplicationContext: initialization completed"
3. ✅ Puedes acceder a: `http://localhost:8080/biblioteca`
4. ✅ No hay errores en la consola relacionados con listeners

## Notas Importantes

- **El error real está en los logs anteriores** - busca mensajes de ERROR o EXCEPTION
- La base de datos **DEBE estar disponible** antes de iniciar el servidor
- Todas las dependencias **DEBEN estar descargadas** correctamente
- El proyecto **DEBE estar compilado** sin errores

---

**IMPORTANTE:** Comparte los logs completos de la consola (especialmente los mensajes de ERROR o EXCEPTION) para identificar la causa exacta del problema.

