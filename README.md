# Secretaría Académica Facultativa (SAF) -- Backend

Backend de la **Secretaría Académica Facultativa (SAF)** de la Facultad
de Derecho y Ciencias Políticas, desarrollado con Java y Spring Boot.

Este repositorio contiene los servicios del lado del servidor que
constituyen la base para la gestión, validación y exposición de
información del sistema SAF. Se complementa con el cliente web
disponible en [`aticfdcp/saf-vue`](https://github.com/aticfdcp/saf-vue).

> **Nota sobre el alcance:** esta documentación se basa en la estructura
> pública del repositorio y en las dependencias declaradas en `pom.xml`.
> Los endpoints, módulos funcionales, parámetros de conexión, perfiles y
> procedimientos de despliegue deben ajustarse a la implementación y
> configuración vigentes. No se publican credenciales ni valores
> sensibles.

------------------------------------------------------------------------

## 1. Descripción general

El backend SAF corresponde a la capa de servicios de la Secretaría
Académica Facultativa. Su propósito es proporcionar la lógica del lado
servidor y los mecanismos de acceso a datos que requiere la aplicación
web.

La solución está construida sobre Spring Boot y utiliza Spring Web para
servicios HTTP, Spring Data JPA para persistencia, Spring Security y JWT
para mecanismos de autenticación/autorización, además de bibliotecas de
apoyo para validación, procesamiento de documentos, imágenes y correo
electrónico.

**Repositorio backend:** <https://github.com/aticfdcp/saf>\
**Repositorio frontend:** <https://github.com/aticfdcp/saf-vue>

## 2. Arquitectura de referencia

La solución SAF se organiza en dos repositorios principales:

``` text
                    USUARIO
                       |
                       v
             Aplicación web SAF
                  (Vue 3)
             aticfdcp/saf-vue
                       |
                 Solicitudes HTTP
                       |
                       v
              Backend SAF API
             (Java / Spring Boot)
                aticfdcp/saf
                       |
          +------------+-------------+
          |            |             |
          v            v             v
       Seguridad   Persistencia   Servicios
        JWT         Spring JPA   complementarios
          |            |          /   |    \
          |            v         PDF Imagen Correo
          |        Base de datos
          |       MariaDB / MySQL
          |
          v
    Autenticación y autorización
```

El diagrama representa las tecnologías y dependencias declaradas. Los
flujos concretos, la topología de infraestructura y las integraciones
deben verificarse contra la configuración de ejecución.

## 3. Tecnologías y componentes

  -----------------------------------------------------------------------
  Tecnología / biblioteca             Uso previsto según dependencias
  ----------------------------------- -----------------------------------
  Java 21                             Plataforma de ejecución y
                                      compilación

  Spring Boot 4.0.10                  Plataforma principal de la
                                      aplicación

  Maven                               Gestión de dependencias y
                                      construcción

  Spring Web                          Servicios y controladores HTTP

  Spring Data JPA                     Persistencia y acceso a datos

  Spring Security                     Seguridad de la aplicación

  JSON Web Token (JJWT)               Creación y validación de tokens JWT

  Hibernate / Jakarta Persistence     Mapeo objeto-relacional mediante
                                      JPA

  MySQL Connector/J                   Conectividad con MySQL

  MariaDB Java Client                 Conectividad con MariaDB

  H2 Database                         Motor de base de datos disponible
                                      como dependencia de ejecución

  Jakarta Validation / Spring         Validación de datos
  Validation                          

  Lombok                              Reducción de código repetitivo

  ModelMapper                         Conversión entre objetos

  Apache PDFBox                       Procesamiento de documentos PDF

  Thumbnailator                       Procesamiento y generación de
                                      miniaturas de imágenes

  Tess4J                              Integración con capacidades OCR
                                      basadas en Tesseract

  Spring Boot Mail                    Envío de correo electrónico

  Thymeleaf                           Procesamiento de plantillas,
                                      incluidas plantillas de correo

  Spring Boot DevTools                Herramientas de apoyo al desarrollo

  Spring Boot Test                    Pruebas automatizadas
  -----------------------------------------------------------------------

Las versiones de las bibliotecas se administran principalmente mediante
el `spring-boot-starter-parent` y las declaraciones del archivo
`pom.xml`.

## 4. Requisitos previos

Para compilar y ejecutar el proyecto se requiere:

-   JDK 21.
-   Maven, o utilizar el Maven Wrapper incluido (`mvnw` / `mvnw.cmd`).
-   Git.
-   Acceso a una instancia de base de datos compatible con la
    configuración de la aplicación.
-   Parámetros de conexión y demás variables de entorno proporcionados
    por el responsable del entorno.
-   Acceso de red a los servicios externos que se utilicen, por ejemplo
    servidor SMTP, cuando corresponda.

Verificar Java:

``` bash
java -version
```

Verificar Maven, si se encuentra instalado:

``` bash
mvn -version
```

## 5. Obtener el código fuente

Clonar el repositorio:

``` bash
git clone https://github.com/aticfdcp/saf.git
cd saf
```

El proyecto incluye Maven Wrapper, por lo que puede construirse sin
instalar Maven globalmente.

En Linux:

``` bash
chmod +x mvnw
./mvnw -version
```

En Windows:

``` powershell
mvnw.cmd -version
```

## 6. Configuración del entorno

Antes de iniciar la aplicación, revisar los archivos de configuración
del proyecto, especialmente:

``` text
src/main/resources/application.properties
src/main/resources/application.yml
```

La existencia y el nombre exacto del archivo de configuración activo
deben comprobarse en la rama utilizada.

### 6.1. Parámetros de base de datos

La aplicación declara dependencias para MariaDB, MySQL y H2. El motor
efectivamente utilizado depende de la configuración del entorno.

Como referencia, Spring Boot permite definir propiedades de conexión
mediante variables de entorno:

``` bash
SPRING_DATASOURCE_URL=
SPRING_DATASOURCE_USERNAME=
SPRING_DATASOURCE_PASSWORD=
```

Ejemplo ilustrativo para una instalación MariaDB:

``` properties
spring.datasource.url=jdbc:mariadb://HOST:3306/BASE_DATOS
spring.datasource.username=USUARIO
spring.datasource.password=${DB_PASSWORD}
```

Los valores anteriores son ejemplos de estructura, no parámetros reales
del SAF. Se deben confirmar el motor, el controlador JDBC, el nombre de
la base de datos, el esquema y la estrategia de inicialización antes de
poner el servicio en funcionamiento.

**Seguridad:** no almacenar contraseñas, claves JWT, credenciales SMTP
ni otros secretos en el repositorio. Utilizar variables de entorno o un
mecanismo institucional de gestión de secretos.

### 6.2. Seguridad y JWT

El proyecto incluye Spring Security y bibliotecas JJWT. La configuración
debe definir, como mínimo, los parámetros que el código requiera para:

-   Firma y validación de tokens.
-   Vigencia de los tokens.
-   Reglas de autenticación y autorización.
-   Protección de rutas y recursos.
-   Manejo seguro de credenciales.

No utilizar claves de ejemplo ni secretos compartidos en el código
fuente. La clave de firma debe ser robusta, privada y distinta entre
desarrollo, pruebas y producción.

### 6.3. Correo electrónico

Se incluye Spring Boot Mail y Thymeleaf para el soporte de envío de
mensajes y procesamiento de plantillas. Si el entorno utiliza esta
capacidad, deben configurarse el servidor SMTP, puerto, mecanismo de
autenticación y parámetros TLS de acuerdo con el servicio institucional
autorizado.

No incluir credenciales SMTP en archivos versionados.

## 7. Ejecución en entorno de desarrollo

Desde la raíz del proyecto, ejecutar:

### Linux

``` bash
./mvnw spring-boot:run
```

### Windows

``` powershell
mvnw.cmd spring-boot:run
```

La aplicación utiliza el puerto predeterminado de Spring Boot (`8080`),
salvo que la configuración del proyecto o del entorno establezca otro.

La dirección local habitual sería:

``` text
http://localhost:8080
```

La disponibilidad de una ruta raíz o de documentación interactiva de API
depende de los controladores y componentes realmente implementados.

## 8. Compilación y empaquetado

Para limpiar y compilar el proyecto:

``` bash
./mvnw clean compile
```

Para ejecutar las pruebas:

``` bash
./mvnw test
```

Para generar el artefacto ejecutable:

``` bash
./mvnw clean package
```

El archivo generado se encontrará normalmente en:

``` text
target/
```

Con la configuración actual del `pom.xml`, el empaquetado predeterminado
es JAR. El archivo WAR aparece como una alternativa comentada en la
configuración y requiere habilitar y ajustar los elementos
correspondientes antes de utilizarla.

## 9. Ejecución del artefacto

Una vez generado el JAR, ejecutar:

``` bash
java -jar target/saf-0.0.1-saf.jar
```

El nombre exacto del artefacto puede variar si se modifica la versión o
la configuración de Maven.

Para establecer parámetros sin incorporarlos al repositorio, se pueden
proporcionar variables de entorno al proceso:

``` bash
export SPRING_DATASOURCE_URL="jdbc:mariadb://HOST:3306/BASE_DATOS"
export SPRING_DATASOURCE_USERNAME="USUARIO"
export SPRING_DATASOURCE_PASSWORD="CLAVE_SEGURA"

java -jar target/saf-0.0.1-saf.jar
```

Este ejemplo es orientativo. Debe completarse con todas las propiedades
que requiera la aplicación.

## 10. Estructura del proyecto

La estructura confirmada en la raíz del repositorio incluye:

``` text
saf/
├── .mvn/
│   └── wrapper/          # Configuración del Maven Wrapper
├── bin/                  # Recursos o scripts auxiliares
├── src/
│   ├── main/             # Código y recursos de la aplicación
│   └── test/             # Pruebas, si están presentes
├── mvnw                  # Maven Wrapper para Linux / Unix
├── mvnw.cmd              # Maven Wrapper para Windows
├── pom.xml               # Configuración Maven y dependencias
└── .gitignore
```

La estructura interna de `src/` debe ampliarse conforme a los paquetes y
módulos que existan efectivamente en la rama de trabajo.

## 11. Integración con el frontend

El cliente web se encuentra en:

<https://github.com/aticfdcp/saf-vue>

La integración se realiza mediante solicitudes HTTP desde el frontend
hacia los servicios publicados por el backend.

Para conectar ambos componentes se debe verificar:

1.  La URL base de la API configurada en el frontend.
2.  El puerto y contexto de publicación del backend.
3.  La configuración CORS para los dominios autorizados.
4.  El mecanismo de autenticación y el formato de los tokens.
5.  Los contratos de datos y códigos de respuesta de cada endpoint.
6.  La conectividad y resolución DNS entre los componentes en el entorno
    de despliegue.

No habilitar CORS de forma indiscriminada. Autorizar únicamente los
orígenes y métodos requeridos.

## 12. Consideraciones de seguridad para producción

-   Utilizar HTTPS con certificados TLS válidos.
-   Mantener Java y las dependencias actualizados.
-   No exponer directamente la base de datos a redes no confiables.
-   Aplicar el principio de mínimo privilegio a las cuentas de base de
    datos.
-   Gestionar secretos fuera del código fuente.
-   Validar entradas y parámetros recibidos por los servicios.
-   Verificar autorización en el servidor para cada operación protegida.
-   Evitar registrar contraseñas, tokens o datos personales en logs.
-   Restringir los orígenes CORS.
-   Definir políticas de respaldo y recuperación de la base de datos.
-   Mantener registros operativos y monitoreo del servicio.
-   Revisar las dependencias y vulnerabilidades antes de cada
    publicación.

## 13. Solución de problemas

### Error de conexión a la base de datos

Verificar que el motor esté activo, que el host y puerto sean
accesibles, que la base de datos exista y que las credenciales tengan
los permisos necesarios. Confirmar también que el controlador JDBC
corresponda al motor seleccionado.

### Error al compilar

Comprobar la versión de Java:

``` bash
java -version
```

Luego limpiar y compilar:

``` bash
./mvnw clean compile
```

Revisar el primer error reportado por Maven y las dependencias que no
pudieron resolverse.

### Error de autenticación o token

Revisar la configuración de Spring Security, la clave de firma, la
vigencia del token, el encabezado de autorización enviado por el
frontend y los permisos asociados al recurso.

### El frontend no puede consumir la API

Comprobar la URL configurada, la disponibilidad del backend, CORS,
HTTPS, certificados TLS y las respuestas del servidor. Utilizar las
herramientas de desarrollo del navegador y los registros del backend
para identificar el origen del error.

## 14. Documentación y mantenimiento

La documentación debe actualizarse cuando se incorporen o modifiquen:

-   Controladores y endpoints.
-   Entidades y relaciones de persistencia.
-   Reglas de negocio.
-   Mecanismos de autenticación y autorización.
-   Configuración de base de datos.
-   Integraciones externas.
-   Procedimientos de compilación y despliegue.

Se recomienda documentar los endpoints mediante una especificación
OpenAPI cuando esta capacidad se incorpore y esté habilitada en el
proyecto.

## 15. Flujo recomendado de contribución

1.  Actualizar la rama de trabajo desde el repositorio remoto.
2.  Crear una rama para la modificación.
3.  Implementar el cambio y actualizar la documentación relacionada.
4.  Ejecutar `./mvnw test`.
5.  Ejecutar `./mvnw clean package`.
6.  Revisar los cambios y solicitar revisión mediante Pull Request.
7.  Integrar los cambios una vez aprobados.

## 16. Licencia y atribuciones

Los términos de uso y distribución deben establecerse en el archivo
`LICENSE` del repositorio. Las dependencias de terceros mantienen sus
respectivas licencias y condiciones de distribución.

------------------------------------------------------------------------

**Secretaría Académica Facultativa (SAF)**\
**Área TIC -- Facultad de Derecho y Ciencias Políticas**\
**Universidad Mayor de San Andrés**
