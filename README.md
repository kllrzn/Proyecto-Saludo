# Mi App Java (Spring Boot + Maven)

Aplicación web en Java que se ejecuta con Maven y se visualiza en el navegador.

## Requisitos previos

- **Java 17 o superior** instalado (`java -version` para comprobarlo)
- **Maven** instalado (`mvn -v` para comprobarlo)
  - Si no tenés Maven, también podés usar el wrapper incluido en muchos proyectos (`./mvnw`), pero este proyecto asume que tenés Maven instalado globalmente.

## Cómo ejecutarlo

1. Abrí una terminal dentro de la carpeta del proyecto (donde está el `pom.xml`):
   ```
   cd javaweb-app
   ```

2. Ejecutá:
   ```
   mvn spring-boot:run
   ```

   La primera vez, Maven va a descargar automáticamente las dependencias (Spring Boot, Tomcat embebido, Thymeleaf, etc.). Necesitás conexión a internet solo para esa primera descarga.

3. Cuando veas en la consola algo como:
   ```
   Aplicacion iniciada correctamente
   Abrila en tu navegador: http://localhost:8080
   ```

4. Abrí tu navegador en:
   ```
   http://localhost:8080
   ```

## Páginas disponibles

| Ruta          | Descripción                          |
|---------------|---------------------------------------|
| `/`           | Página de inicio                      |
| `/productos`  | Listado de ejemplo                    |
| `/contacto`   | Formulario de contacto (demo)         |
| `/saludo?nombre=Juan` | Página generada dinámicamente |

## Cómo generar un .jar ejecutable (opcional)

```
mvn clean package
java -jar target/webapp-1.0.0.jar
```

Esto genera un único archivo `.jar` que ya incluye el servidor web embebido, así que se puede ejecutar en cualquier máquina con Java 17+ instalado, sin necesidad de instalar nada más.

## Estructura del proyecto

```
javaweb-app/
├── pom.xml
└── src/main/
    ├── java/com/example/webapp/
    │   ├── WebAppApplication.java      (clase principal)
    │   └── controller/HomeController.java  (rutas/vistas)
    └── resources/
        ├── application.properties
        ├── static/css/style.css
        └── templates/
            ├── index.html
            ├── productos.html
            ├── contacto.html
            └── saludo.html
```

## Cómo agregar más páginas

1. Creá un nuevo método en `HomeController.java` con `@GetMapping("/tu-ruta")`.
2. Creá el archivo `.html` correspondiente en `src/main/resources/templates/`.
3. Agregá el link en la barra de navegación (`.navbar nav`) de cada página.
