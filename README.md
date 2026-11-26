# Ejemplo Proyecto Spring 
> DAGSS 2026-2027, semana 5

- Construido sobre proyecto [practica-4-spring-rest](https://github.com/DAGSS-ESEI/practica-4-spring-rest)
- Ejemplo de uso de `Specifications` (Spring DATA JPA) y `Pageable` 

## Previo
### Requisitos previos

- Servidor de BD MySQL 8.0.46 (o compatible)
- Java 25 (OpenJDK 25 u Oracle JDK 25)
- Maven 3.9.8
- (opcional) GIT
- (opcional) IDE Java (VSCode, Eclipse, Netbeans, IntelliJ)
- (recomendable) extensión *Spring Boot Extension Pack* en VSCode.

**Nota:** En los equipos de laboratorio puede ser conveniente establecer la variable de entorno `JAVA_HOME`, para que `mvn` compile y ejecute siempre con el mismo JDK.

```sh 
export JAVA_HOME=/usr/lib/jvm/jdk-25

export PATH=$JAVA_HOME/bin:$PATH 
```

*Ajustad la ruta a la instalación de Java 25 disponible en vuestro equipo.*

### Crear BD para los ejemplos  (si no se ha hecho antes)

* Crear BD "pruebas_dagss" en MySQL 

```
mysql -u root -p    [pedirá la contraseña de MySQL]

mysql> create database pruebas_dagss;
mysql> create user dagss@localhost identified by "dagss";
mysql> grant all privileges on pruebas_dagss.* to dagss@localhost;

```

Adicionalmente, puede ser necesario establecer un formato de fecha compatible
```
mysql> set @@global.time_zone = '+00:00';
mysql> set @@session.time_zone = '+00:00';
```

#### Con servidor de BD en contenedor Docker

Para no instalar MySQL localmente puede arrancarse un contenedor Docker (los datos se guardarán en un volumen gestionado por Docker llamado `dagss_mysql_dbdata`):

```bash
docker run -d --rm --name dagss-mysql \
  -e MYSQL_DATABASE=pruebas_dagss \
  -e MYSQL_USER=dagss \
  -e MYSQL_PASSWORD=dagss \
  -e MYSQL_ROOT_PASSWORD=rootpass \
  -p 3307:3306 \
  -v dagss_mysql_dbdata:/var/lib/mysql \
  mysql:8.0.46
```

Y probar:

```bash
docker exec -it dagss-mysql mysql -udagss -pdagss --default-character-set=utf8mb4 pruebas_dagss -e "SHOW TABLES;"
```

En este caso, configurar en `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3307/pruebas_dagss
```

### Configurar _Datasource_

Editar fichero `src/main/resources/application.properties` y establecer los valores de conexión a la BD:

```properties
# Docker (3307); para MySQL local usa jdbc:mysql://localhost:3306/pruebas_dagss
spring.datasource.url=jdbc:mysql://localhost:3307/pruebas_dagss
spring.datasource.username=dagss
spring.datasource.password=dagss
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.properties.hibernate.show_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.naming.physical-strategy=org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl
# detalles en https://www.baeldung.com/hibernate-field-naming-spring-boot
```

**Nota:** con `create-drop`, Hibernate crea el esquema al arrancar y lo elimina al parar la aplicación; los datos no se conservan entre ejecuciones.

## Estructura del proyecto

En esta actualización del proyecto, se han hecho los siguientes cambios:

### 1. Implementación de Spring Data JPA Specifications
- **`ClienteSpecifications`**: Nueva clase en el paquete `daos` que proporciona especificaciones reutilizables para construir consultas dinámicas:
  - `tieneNombre(String)`: Búsqueda por nombre con coincidencia parcial (contains) e insensible a mayúsculas/minúsculas
  - `viveEnLocalidad(String)`: Búsqueda por localidad con coincidencia parcial e insensible a mayúsculas/minúsculas
  - `fromFilter(ClienteFilter)`: Método que combina especificaciones según los filtros proporcionados

- **`ClienteDao`**: Ahora implementa `JpaSpecificationExecutor<Cliente>`, lo que permite ejecutar consultas usando Specifications y obtener resultados paginados

Puedes encontrar más información sobre `Specification` y `JpaSpecificationExecutor` [aquí](https://docs.spring.io/spring-data/jpa/reference/jpa/specifications.html).

### 2. Filtrado y Paginación
- **`ClienteFilter`**: Nuevo POJO en el paquete `servicios` que encapsula los criterios de búsqueda opcionales (nombre y localidad)

- **`ClienteService` y `ClienteServiceImpl`**: 
  - Simplificado a un único método `buscarTodos(ClienteFilter, Pageable)` que reemplaza los anteriores métodos `buscarTodos()`, `buscarPorNombre()` y `buscarPorLocalidad()`
  - Utiliza Specifications para construir consultas dinámicas desacopladas de la implementación del repositorio

### 3. API REST mejorado
- **`ClienteController`**: 
  - Consolidado en un único endpoint `GET /api/clientes` que acepta parámetros opcionales de filtrado (`nombre`, `localidad`) y paginación (`page`, `size`, `sort`)
  - Retorna objetos `Page<Cliente>` con metadatos de paginación (total de elementos, total de páginas, etc.)
  - Búsquedas más flexibles y eficientes con soporte para combinación de filtros
  
  Además, el uso de `Pageable` aporta:
  - Paginación automática: control de página (`page`) y tamaño (`size`) sin lógica adicional en el controlador
  - Ordenación configurable: vía parámetro `sort=campo,direccion` (por ejemplo, `sort=nombre,asc`)
  - Respuestas enriquecidas: `Page<T>` serializa contenido y metadatos (conteo total, páginas, tamaño), facilitando la construcción de UIs y clientes

Nota: `Pageable` es parte de Spring Data, pero Spring MVC puede construir automáticamente instancias de `Pageable` a partir de los parámetros de la query string (`page`, `size`, `sort`) cuando se declara un parámetro `Pageable` en el método del controlador (ver ejemplos).

## Ejecución del proyecto y pruebas:

Ejecuta el proyecto:
- En Spring Tool Suite: Proyecto 'pedidos-spring' `[botón derecho] > Run As > Spring Boot App`.
- Desde línea de comandos:
```sh
mvn spring-boot:run
```

**Notas**: 

* El .jar resultante ejecuta su propio contenedor de Servlet Apache Tomcat embebido, desplegando la aplicación en http://localhost:8080/api
* Se puede acceder desde el navegador o mediante  `curl -v` a las URIs del API:

### Ejemplos de consultas a clientes (con filtrado y paginación):

```sh
# Obtener todos los clientes (paginación por defecto: página 0, tamaño 20)
curl http://localhost:8080/api/clientes

# Filtrar por nombre (búsqueda case-insensitive, coincidencia parcial)
curl http://localhost:8080/api/clientes?nombre=juan

# Filtrar por localidad (búsqueda case-insensitive, coincidencia parcial)
curl http://localhost:8080/api/clientes?localidad=ourense

# Combinar filtros: nombre y localidad
curl "http://localhost:8080/api/clientes?nombre=lopez&localidad=ourense"

# Paginación: segunda página con 10 elementos por página
curl "http://localhost:8080/api/clientes?page=1&size=10"

# Paginación con ordenación: ordenar por nombre ascendente
curl "http://localhost:8080/api/clientes?sort=nombre,asc"

# Combinando todo: filtros, paginación y ordenación
curl "http://localhost:8080/api/clientes?nombre=maria&localidad=ourense&page=0&size=5&sort=nombre,asc"

# Obtener un cliente específico por DNI
curl http://localhost:8080/api/clientes/11111111A
```

**Pruebas**:
* **Recomendado:** abrir [`requests.http`](requests.http) en VS Code con la extensión **REST Client** y pulsar "Send Request".
* También puedes usar `curl`: ejemplos en [`doc/peticiones_REST.md`](doc/peticiones_REST.md).
