# Solución: Proyecto no aparece en "Add and Remove" del Servidor

Si tu proyecto **no aparece** en el diálogo "Add and Remove" cuando intentas agregarlo al servidor Tomcat en Eclipse, sigue estos pasos:

## Solución Paso a Paso

### Paso 1: Verificar que el Proyecto sea "Dynamic Web Project"

1. **Click derecho en el proyecto** → **Properties**
2. Ve a **Project Facets**
3. Verifica que esté marcado:
   - ✅ **Java** (versión 17)
   - ✅ **Dynamic Web Project** (versión 4.0) ← **MUY IMPORTANTE**
4. Si **NO está marcado** "Dynamic Web Project":
   - Marca la casilla
   - Si aparece un error, haz clic en **Further configuration available...**
   - En **Content directory**, asegúrate de que diga: `src/main/webapp`
   - En **Generate web.xml deployment descriptor**, marca la casilla
   - Haz clic en **OK**
5. Haz clic en **Apply and Close**

### Paso 2: Actualizar el Proyecto Maven

1. **Click derecho en el proyecto** → **Maven** → **Update Project...**
2. Marca las siguientes opciones:
   - ✅ **Force Update of Snapshots/Releases**
   - ✅ **Update project configuration from pom.xml**
3. Haz clic en **OK**
4. Espera a que termine la actualización

### Paso 3: Refrescar el Proyecto

1. **Click derecho en el proyecto** → **Refresh** (o presiona **F5**)
2. Espera a que Eclipse actualice la estructura del proyecto

### Paso 4: Verificar la Estructura del Proyecto

Asegúrate de que el proyecto tenga esta estructura:

```
sistema-gestion-biblioteca/
├── src/
│   ├── main/
│   │   ├── java/
│   │   ├── resources/
│   │   └── webapp/          ← DEBE EXISTIR
│   │       └── WEB-INF/
│   │           └── web.xml   ← DEBE EXISTIR
│   └── test/
├── pom.xml
└── .project
```

### Paso 5: Limpiar y Reconstruir

1. **Click derecho en el proyecto** → **Clean...**
2. Selecciona tu proyecto
3. Haz clic en **OK**
4. Espera a que termine la limpieza
5. **Click derecho en el proyecto** → **Build Project**

### Paso 6: Verificar la Configuración del Servidor

1. Ve a la pestaña **Servers**
2. Si no tienes un servidor configurado:
   - Click derecho en el área → **New → Server**
   - Selecciona **Apache → Tomcat v9.0 Server** (o v10.0)
   - Configura la ruta de instalación de Tomcat
   - Selecciona **Java 17** como JRE
   - Haz clic en **Finish**

### Paso 7: Intentar Agregar el Proyecto Nuevamente

1. En la pestaña **Servers**, click derecho en el servidor → **Add and Remove...**
2. Ahora deberías ver **sistema-gestion-biblioteca** en la lista de la izquierda
3. Si aparece, selecciónalo y haz clic en **Add >**
4. Haz clic en **Finish**

## Soluciones Alternativas

### Si AÚN no aparece el proyecto:

#### Opción A: Convertir Manualmente a Dynamic Web Project

1. **Click derecho en el proyecto** → **Properties**
2. Ve a **Project Facets**
3. Si "Dynamic Web Project" no está disponible:
   - Desmarca todas las facetas
   - Haz clic en **Apply**
   - Vuelve a marcar:
     - **Java** (17)
     - **Dynamic Web Project** (4.0)
   - Haz clic en **Apply and Close**

#### Opción B: Reimportar el Proyecto

1. **Cierra Eclipse**
2. Elimina los archivos de configuración de Eclipse (opcional):
   - `.settings/` (si existe)
   - `.classpath`
   - `.project`
3. **Abre Eclipse**
4. **File → Import → Maven → Existing Maven Projects**
5. Selecciona la carpeta del proyecto
6. Marca **Add project(s) to working set** (opcional)
7. Haz clic en **Finish**

#### Opción C: Usar "Run on Server" Directamente

1. **Click derecho en el proyecto** → **Run As** → **Run on Server...**
2. Selecciona el servidor Tomcat
3. Haz clic en **Finish**
4. Esto debería agregar automáticamente el proyecto al servidor

### Opción D: Agregar Manualmente al Servidor

1. En la pestaña **Servers**, expande tu servidor Tomcat
2. Click derecho en el servidor → **Add and Remove...**
3. Si el proyecto no aparece, intenta:
   - Cerrar y reabrir el diálogo
   - Refrescar el workspace: **File → Refresh** (F5)
   - Reiniciar Eclipse

## Verificar que Funcionó

Después de seguir los pasos, verifica:

1. El proyecto debería aparecer en la pestaña **Servers** bajo el servidor Tomcat
2. Deberías poder hacer click derecho en el servidor → **Start**
3. El proyecto debería desplegarse en: `http://localhost:8080/biblioteca`

## Errores Comunes y Soluciones

### Error: "The project cannot be built until build path errors are resolved"

**Solución:**
1. **Click derecho en el proyecto** → **Properties** → **Java Build Path**
2. Ve a la pestaña **Libraries**
3. Verifica que no haya referencias rotas (marcadas con ❌)
4. Si hay errores, elimínalos y actualiza Maven

### Error: "Dynamic Web Module 4.0 requires Java 1.8 or newer"

**Solución:**
1. Verifica que estés usando **Java 17**
2. **Window → Preferences → Java → Installed JREs**
3. Asegúrate de que Java 17 esté configurado
4. En las propiedades del proyecto, verifica que use Java 17

### El proyecto aparece pero no se puede iniciar

**Solución:**
1. Verifica que `web.xml` exista en `src/main/webapp/WEB-INF/`
2. Verifica que el **Context root** sea `/biblioteca`
3. Revisa los logs del servidor en la consola de Eclipse

## Notas Importantes

- El proyecto **DEBE** tener `packaging` como `war` en el `pom.xml` ✅ (ya está configurado)
- El proyecto **DEBE** tener la carpeta `src/main/webapp` ✅ (ya existe)
- El proyecto **DEBE** tener `web.xml` en `src/main/webapp/WEB-INF/` ✅ (ya existe)
- El proyecto **DEBE** estar configurado como "Dynamic Web Project" en las facetas

Si después de seguir todos estos pasos el proyecto aún no aparece, puede ser un problema con la instalación de Eclipse o con los plugins de Maven. En ese caso, considera reinstalar Eclipse IDE for Enterprise Java and Web Developers.

