# Módulo de Inventario con JDBC (AA2-EV01)

Módulo en consola desarrollado en **Java 17** que realiza conexión a **MySQL** mediante **JDBC** y
implementa las operaciones **CRUD** (Crear, Consultar, Actualizar y Eliminar) sobre la tabla `producto`.

## Estructura del proyecto

```
inventario-jdbc/
├── pom.xml
├── README.md
├── .gitignore
├── sql/
│   └── schema.sql
└── src/main/java/co/edu/sena/inventario/
    ├── Main.java                 (menú de consola)
    ├── config/ConexionBD.java    (conexión JDBC)
    ├── modelo/Producto.java      (entidad)
    └── dao/
        ├── ProductoDAO.java      (contrato CRUD)
        └── ProductoDAOImpl.java  (implementación JDBC)
```

## Requisitos

- JDK 17 o superior
- Maven 3.8 o superior
- MySQL 8 (o XAMPP con MySQL/MariaDB)

## Ejecución

1. Ejecutar `sql/schema.sql` en MySQL (phpMyAdmin o consola).
2. Si el usuario o la clave de MySQL no son `root` / vacío, definir variables de entorno:
   `DB_URL`, `DB_USUARIO`, `DB_CLAVE`.
3. Compilar y empaquetar:
   `mvn clean package`
4. Ejecutar:
   `java -jar target/inventario-jdbc-1.0.0.jar`

## Estándares de codificación aplicados

| Elemento | Convención | Ejemplo |
|---|---|---|
| Paquetes | minúsculas, sin guiones | `co.edu.sena.inventario.dao` |
| Clases e interfaces | UpperCamelCase | `ProductoDAOImpl` |
| Métodos y variables | lowerCamelCase | `buscarPorId`, `idProducto` |
| Constantes | MAYÚSCULAS_CON_GUIONES | `SQL_INSERTAR` |
| Indentación | 4 espacios | — |
| Métodos | una sola tarea, idealmente menos de 20 líneas | `mapearProducto` |

## Control de versiones

El proyecto se versiona con Git y se publica en GitHub. El enlace del repositorio está en el archivo
`enlace_repositorio.txt` incluido en la entrega.
