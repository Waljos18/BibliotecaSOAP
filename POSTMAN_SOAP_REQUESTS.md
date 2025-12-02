# Guía para Probar el Servicio SOAP en Postman

## Configuración del Servicio

- **URL Base**: `http://localhost:8080/BibliotecaSOAP-JAXWS/ws/biblioteca`
- **WSDL**: `http://localhost:8080/BibliotecaSOAP-JAXWS/ws/biblioteca?wsdl`
- **Namespace**: `http://soap.idat.com/`

## Pasos para Probar en Postman

### 1. Obtener el WSDL
Primero, despliega el proyecto en tu servidor (Tomcat, etc.) y accede a:
```
GET http://localhost:8080/BibliotecaSOAP-JAXWS/ws/biblioteca?wsdl
```

### 2. Configurar Request en Postman

1. **Método**: `POST`
2. **URL**: `http://localhost:8080/BibliotecaSOAP-JAXWS/ws/biblioteca`
3. **Headers**:
   - `Content-Type: text/xml; charset=utf-8`
   - `SOAPAction: ""` (puede estar vacío o contener el nombre de la operación)

---

## Operación 1: buscarLibro

**Request Body**:
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:soap="http://soap.idat.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <soap:buscarLibro>
         <codigoLibro>1001</codigoLibro>
      </soap:buscarLibro>
   </soapenv:Body>
</soapenv:Envelope>
```

**Códigos de prueba**:
- `1001` - Introducción a la Programación
- `1002` - Cálculo Diferencial
- `1003` - Física Universitaria
- `1004` - Química General
- `9999` - Error (libro no encontrado)

**Respuesta esperada** (éxito):
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:buscarLibroResponse xmlns:ns2="http://soap.idat.com/">
         <return>Código: 1001 | Título: Introducción a la Programación - Thomas Cormen</return>
      </ns2:buscarLibroResponse>
   </soap:Body>
</soap:Envelope>
```

---

## Operación 2: listarLibros

**Request Body**:
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:soap="http://soap.idat.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <soap:listarLibros/>
   </soapenv:Body>
</soapenv:Envelope>
```

**Respuesta esperada**:
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:listarLibrosResponse xmlns:ns2="http://soap.idat.com/">
         <return>Introducción a la Programación - Thomas Cormen</return>
         <return>Cálculo Diferencial - James Stewart</return>
         <return>Física Universitaria - Sears &amp; Zemansky</return>
         <return>Química General - Raymond Chang</return>
      </ns2:listarLibrosResponse>
   </soap:Body>
</soap:Envelope>
```

---

## Operación 3: realizarPrestamo

**Request Body**:
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:soap="http://soap.idat.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <soap:realizarPrestamo>
         <codigoEstudiante>20210001</codigoEstudiante>
         <codigoLibro>1001</codigoLibro>
      </soap:realizarPrestamo>
   </soapenv:Body>
</soapenv:Envelope>
```

**Códigos de prueba**:
- **Estudiantes**: `20210001` (Juan Pérez Gómez), `20210002` (María López Ruiz)
- **Libros**: `1001`, `1002`, `1003`, `1004`

**Respuesta esperada** (éxito):
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:realizarPrestamoResponse xmlns:ns2="http://soap.idat.com/">
         <return>Préstamo registrado exitosamente
Estudiante: 20210001 - Juan Pérez Gómez
Libro: 1001 - Introducción a la Programación - Thomas Cormen
Fecha: [fecha actual]</return>
      </ns2:realizarPrestamoResponse>
   </soap:Body>
</soap:Envelope>
```

**Respuesta esperada** (error):
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
   <soap:Body>
      <ns2:realizarPrestamoResponse xmlns:ns2="http://soap.idat.com/">
         <return>Error: Estudiante o libro no encontrado</return>
      </ns2:realizarPrestamoResponse>
   </soap:Body>
</soap:Envelope>
```

---

## Notas Importantes

1. **Namespace**: El namespace puede variar según la implementación. Si los requests fallan, verifica el WSDL para obtener el namespace correcto.

2. **Puerto**: Asegúrate de que el puerto (8080) coincida con el de tu servidor.

3. **Context Root**: Si el contexto de tu aplicación es diferente, ajusta la URL base.

4. **SOAPAction**: Algunos servidores requieren el header `SOAPAction`. Puedes probar con:
   - `SOAPAction: "buscarLibro"`
   - `SOAPAction: "listarLibros"`
   - `SOAPAction: "realizarPrestamo"`

5. **Formato**: Postman puede tener problemas con el formato XML. Asegúrate de que el body esté en formato "raw" y seleccionado como "XML".

---

## Colección de Postman

Puedes crear una colección en Postman con estos 3 requests para facilitar las pruebas.

