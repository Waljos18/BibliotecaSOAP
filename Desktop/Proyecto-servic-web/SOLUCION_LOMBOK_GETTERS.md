# Solución: Problemas con Métodos Getter/Setter (Lombok)

## Problema

Los métodos `usuario.get...()`, `libro.get...()`, `prestamo.get...()` no se reconocen en Eclipse, mostrando errores como:
- "The method getXXX() is undefined for the type Usuario"
- "Cannot resolve method 'getIdUsuario()'"

## Causa

Las clases de modelo (`Usuario`, `Libro`, `Prestamo`) usan **Lombok** con la anotación `@Data` para generar automáticamente los métodos getter/setter. Eclipse necesita tener configurado el procesador de anotaciones de Lombok.

## Solución Paso a Paso

### Paso 1: Instalar Lombok en Eclipse

1. **Descarga Lombok:**
   - Ve a: https://projectlombok.org/download
   - Descarga el archivo `lombok.jar`

2. **Instala Lombok en Eclipse:**
   - Abre una terminal en la carpeta donde descargaste `lombok.jar`
   - Ejecuta:
     ```bash
     java -jar lombok.jar
     ```
   - Se abrirá un instalador
   - Haz clic en **Specify location...**
   - Navega a la carpeta de instalación de Eclipse
     - Ejemplo: `C:\eclipse\eclipse.exe`
   - Haz clic en **Install / Update**
   - Haz clic en **Quit installer**
   - **Reinicia Eclipse**

### Paso 2: Habilitar Procesamiento de Anotaciones en Eclipse

1. **Click derecho en el proyecto → Properties**
2. Ve a **Java Compiler → Annotation Processing**
3. Marca:
   - ✅ **Enable annotation processing**
   - ✅ **Enable processing in editor**
4. Haz clic en **Apply and Close**

### Paso 3: Verificar que Lombok esté en el Build Path

1. **Click derecho en el proyecto → Properties**
2. Ve a **Java Build Path → Libraries**
3. Verifica que aparezca:
   - `Maven: org.projectlombok:lombok:1.18.24`
4. Si no aparece o tiene un ❌:
   - **Maven → Update Project...**
   - Marca **Force Update of Snapshots/Releases**
   - Haz clic en **OK**

### Paso 4: Limpiar y Recompilar

1. **Click derecho en el proyecto → Clean...**
2. Selecciona tu proyecto
3. Haz clic en **OK**
4. **Click derecho en el proyecto → Build Project**

### Paso 5: Verificar que Funcionó

1. Abre `Usuario.java`
2. Coloca el cursor sobre `@Data`
3. Deberías ver la documentación de Lombok
4. Abre cualquier clase que use `usuario.getIdUsuario()`
5. El método debería aparecer sin errores

## Verificación Rápida

### Opción 1: Verificar en el Código

Abre `UsuarioServiceImpl.java` y verifica que estos métodos funcionen:
```java
usuario.getIdUsuario()        // ✅ Sin error
usuario.getNombre()           // ✅ Sin error
usuario.getEmail()            // ✅ Sin error
usuario.getTipoUsuario()      // ✅ Sin error
```

### Opción 2: Verificar que Lombok Esté Instalado

1. **Help → About Eclipse IDE**
2. Haz clic en **Installation Details**
3. Ve a la pestaña **Plug-ins**
4. Busca "lombok"
5. Deberías ver "Lombok" en la lista

## Si Lombok No Se Instala Correctamente

### Opción Alternativa: Generar Getters/Setters Manualmente

Si no puedes instalar Lombok, puedes generar los métodos manualmente:

1. **Click derecho en la clase `Usuario.java`**
2. **Source → Generate Getters and Setters...**
3. Selecciona todos los campos
4. Haz clic en **Generate**

**NOTA:** Esto requiere eliminar la anotación `@Data` de Lombok.

## Configuración del Proyecto para Lombok

El `pom.xml` ya tiene Lombok configurado:

```xml
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <version>1.18.24</version>
    <optional>true</optional>
</dependency>
```

## Solución Rápida (Sin Instalar Lombok)

Si no puedes instalar Lombok, puedes usar esta alternativa:

### 1. Eliminar `@Data` y Generar Métodos Manualmente

Para cada clase de modelo (`Usuario`, `Libro`, `Prestamo`):

1. Elimina las anotaciones:
   ```java
   // Eliminar estas líneas:
   @Data
   @NoArgsConstructor
   @AllArgsConstructor
   ```

2. Genera getters/setters:
   - **Click derecho en la clase → Source → Generate Getters and Setters...**
   - Selecciona todos los campos
   - Haz clic en **Generate**

3. Genera constructores:
   - **Click derecho en la clase → Source → Generate Constructor using Fields...**
   - Genera constructor sin argumentos (vacío)
   - Genera constructor con todos los campos

## Verificar que Lombok Funciona

### Test Rápido

1. Abre `Usuario.java`
2. Agrega temporalmente este método para probar:
   ```java
   public void testLombok() {
       Usuario u = new Usuario();
       u.setNombre("Test");  // Si esto funciona, Lombok está OK
       String nombre = u.getNombre();  // Si esto funciona, Lombok está OK
   }
   ```

Si ambos métodos (`setNombre` y `getNombre`) funcionan sin errores, Lombok está configurado correctamente.

## Errores Comunes

### Error: "Lombok needs to be enabled as an annotation processor"

**Solución:**
1. **Properties → Java Compiler → Annotation Processing**
2. Marca **Enable annotation processing**
3. Haz clic en **Apply and Close**
4. **Clean** y **Build** el proyecto

### Error: "Cannot find symbol: method getIdUsuario()"

**Solución:**
1. Verifica que Lombok esté instalado en Eclipse
2. Verifica que `lombok.jar` esté en el Build Path
3. **Maven → Update Project...**
4. **Clean** y **Build** el proyecto

### Error: "The import lombok cannot be resolved"

**Solución:**
1. **Maven → Update Project...**
2. Verifica que Lombok esté en el `pom.xml`
3. Verifica que la versión sea correcta (1.18.24)

## Comandos Útiles

Desde la terminal:

```bash
# Verificar que Lombok esté descargado
mvn dependency:tree | grep lombok

# Compilar el proyecto (Lombok procesará las anotaciones)
mvn clean compile
```

## Notas Importantes

- ✅ Lombok debe estar **instalado en Eclipse** (no solo en el proyecto)
- ✅ El procesamiento de anotaciones debe estar **habilitado**
- ✅ El proyecto debe estar **compilado** para que Lombok genere los métodos
- ✅ Después de instalar Lombok, **reinicia Eclipse**

---

**Si el problema persiste después de instalar Lombok**, comparte:
1. Una captura de pantalla de **Properties → Java Compiler → Annotation Processing**
2. El resultado de **Help → About Eclipse IDE → Installation Details → Plug-ins** (busca "lombok")

