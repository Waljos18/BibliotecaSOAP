# Solución: Error "BeanFactory not initialized or already closed"

## Error Encontrado

```
GRAVE: Excepción enviando evento de contexto destruido a instancia de escuchador de clase [org.springframework.web.context.ContextLoaderListener]
java.lang.IllegalStateException: BeanFactory not initialized or already closed - call 'refresh' before accessing beans via the ApplicationContext
```

## Causa del Problema

Este error ocurre cuando:
1. El `ContextLoaderListener` intenta cerrar un contexto de Spring que no se inicializó correctamente
2. El contexto se está cerrando antes de que se complete la inicialización
3. Hay un problema con la configuración de Java Config en `web.xml`

## Solución Aplicada

### 1. Configuración de `web.xml`

Se agregó el parámetro `contextClass` para indicar a Spring que use Java Config (anotaciones) en lugar de XML:

```xml
<context-param>
    <param-name>contextClass</param-name>
    <param-value>org.springframework.web.context.support.AnnotationConfigWebApplicationContext</param-value>
</context-param>
```

### 2. Actualización de `SpringConfig`

Se actualizó el `@ComponentScan` para incluir el paquete `com.biblioteca.config`:

```java
@ComponentScan(basePackages = {
    "com.biblioteca.service",
    "com.biblioteca.repository",
    "com.biblioteca.security",
    "com.biblioteca.soap",
    "com.biblioteca.rest",
    "com.biblioteca.config"  // ← Agregado
})
```

## Pasos para Verificar la Solución

### 1. Limpiar el Proyecto

1. **Click derecho en el proyecto → Clean...**
2. Selecciona tu proyecto
3. Haz clic en **OK**

### 2. Recompilar

1. **Click derecho en el proyecto → Build Project**
2. Espera a que termine la compilación

### 3. Reiniciar el Servidor

1. En la pestaña **Servers**, click derecho en el servidor → **Stop**
2. Espera a que se detenga completamente
3. Click derecho en el servidor → **Clean...**
4. Selecciona el servidor y haz clic en **OK**
5. Click derecho en el servidor → **Start**

### 4. Verificar los Logs

Revisa la consola de Eclipse. Deberías ver:
- ✅ Mensajes de inicialización de Spring sin errores
- ✅ "Root WebApplicationContext: initialization completed"
- ✅ El servidor iniciando correctamente

## Si el Error Persiste

### Opción 1: Verificar la Base de Datos

El error puede ocurrir si la base de datos no está disponible:

1. Verifica que MySQL esté ejecutándose
2. Verifica que la base de datos `biblioteca_db` exista
3. Verifica las credenciales en `application.properties`

### Opción 2: Verificar las Dependencias

1. **Click derecho en el proyecto → Maven → Update Project...**
2. Marca **Force Update of Snapshots/Releases**
3. Haz clic en **OK**

### Opción 3: Revisar los Logs Completos

1. En la consola de Eclipse, busca mensajes de error anteriores al error de "BeanFactory"
2. Los errores anteriores pueden indicar la causa real del problema
3. Busca errores relacionados con:
   - Conexión a la base de datos
   - Clases no encontradas
   - Dependencias faltantes

### Opción 4: Verificar la Configuración de JDK

1. **Window → Preferences → Java → Installed JREs**
2. Verifica que esté usando **JDK 1.8**
3. En las propiedades del proyecto, verifica que use **Java 1.8**

## Configuración Correcta del web.xml

El `web.xml` debe tener esta estructura:

```xml
<!-- Context Parameters -->
<context-param>
    <param-name>contextClass</param-name>
    <param-value>org.springframework.web.context.support.AnnotationConfigWebApplicationContext</param-value>
</context-param>
<context-param>
    <param-name>contextConfigLocation</param-name>
    <param-value>com.biblioteca.config.SpringConfig</param-value>
</context-param>

<!-- Spring Context Listener -->
<listener>
    <listener-class>org.springframework.web.context.ContextLoaderListener</listener-class>
</listener>
```

## Verificación Final

Después de aplicar la solución, verifica:

1. ✅ El servidor inicia sin errores GRAVE
2. ✅ Los logs muestran "Root WebApplicationContext: initialization completed"
3. ✅ Puedes acceder a: `http://localhost:8080/biblioteca`
4. ✅ El WSDL está disponible: `http://localhost:8080/biblioteca/soap/BibliotecaSOAP?wsdl`

## Notas Importantes

- El parámetro `contextClass` es **esencial** cuando se usa Java Config
- El `@ComponentScan` debe incluir el paquete `com.biblioteca.config`
- Asegúrate de que la base de datos esté disponible antes de iniciar el servidor
- El orden de los listeners y servlets en `web.xml` es importante

---

**Si el problema persiste**, comparte los logs completos de la consola para identificar la causa exacta.

