# 📚 Proyecto de Consola: Buscador de Libros con Spring Boot y PostgreSQL
Este proyecto fue desarrollado como parte del desafío de estudio del programa **Oracle Next Education (ONE) de Alura Latam**. 
Es una aplicación de consola que permite buscar libros mediante la API pública de [Gutendex](https://gutendex.com/), 
registrar libros y autores en una base de datos PostgreSQL y mostrar información relevante desde un menú interactivo.
## ⚙️ Tecnologías y herramientas utilizadas
- Java 17+
- Spring Boot 3
- Spring Data JPA
- PostgreSQL
- API REST (Gutendex)
- Maven
- Lombok
- IDE: IntelliJ IDEA
## 🧩 Estructura del proyecto
com.stackjab.libros  
├── api  
│   ├── AutorDTO.java  
│   ├── LibroDTO.java  
│   └── ResultadoDTO.java  
├── model  
│   ├── Autor.java  
│   └── Libro.java  
├── principal  
│   └── Principal.java  
├── repository  
│   ├── AutorRepository.java  
│   ├── LibroRepository.java  
│   └── IConvierteDatos.java  
├── service  
│   ├── AutorService.java  
│   ├── LibroService.java  
│   ├── ConsumoAPI.java  
│   └── ConvierteDatos.java  
└── LibrosApplication.java
## 🗃️ Base de Datos
Se utilizó **PostgreSQL**. Se crearon dos tablas: `autor` y `libro`. 
El proyecto está conectado con la base de datos a través del archivo `application.properties`.
### Configuración de ejemplo (`application.properties`)
spring.datasource.url=jdbc:postgresql://localhost:5432/libros  
spring.datasource.username=tu_usuario  
spring.datasource.password=tu_contraseña  
spring.jpa.hibernate.ddl-auto=update  
spring.jpa.show-sql=true  
spring.jpa.properties.hibernate.format_sql=true
## 📌 Funcionalidades principales
El sistema ofrece el siguiente menú interactivo desde la consola:  
📚 MENÚ PRINCIPAL  
1. Buscar libro por título:
2. Listar todos los libros:
3. Buscar autores por nombre:
4. Buscar autores vivos:
5. Buscar libros por idioma:
9. Salir
## 📡 API Externa - Gutendex
Se utiliza la API pública de Gutendex para obtener libros y autores.  
Ejemplo de llamada:  
GET https://gutendex.com/books/?search=pride+and+prejudice  
La información se transforma mediante DTOs y luego se almacena en la base de datos.
## 🚀 Cómo ejecutar el proyecto
1. Clona el repositorio:  
   git clone https://github.com/tu_usuario/libros.git  
   cd libros
2. Asegúrate de tener PostgreSQL corriendo y con una base de datos creada llamada `libros`.
3. Configura el archivo `application.properties` con tus credenciales.
4. Abre el proyecto con **IntelliJ IDEA** (usado para desarrollar este proyecto).
5. Ejecuta la clase `Principal.java` o la clase `LibrosApplication.java`.
## ✨ Créditos
Proyecto realizado como parte del programa Oracle Next Education (ONE) de Alura Latam – 2025.
