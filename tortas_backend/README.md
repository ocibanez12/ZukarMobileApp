# 🎂 Zukar - Backend API

Backend desarrollado con Spring Boot para el marketplace de pasteles artesanales.

## 📋 Requisitos

- Java 17+
- Maven 3.6+ (incluido como `mvnw`)
- MySQL 8.0+

## 🗄️ Base de Datos

1. Crear la base de datos:
```sql
CREATE DATABASE tortas_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. Configurar credenciales en `src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=tu_password
```

## 📦 Instalación

Las dependencias se instalan automáticamente al compilar:

**Windows:**
```bash
.\mvnw.cmd clean install
```

**Linux/Mac:**
```bash
./mvnw clean install
```

## 🚀 Ejecutar

**Windows:**
```bash
.\mvnw.cmd spring-boot:run
```

**Linux/Mac:**
```bash
./mvnw spring-boot:run
```

El servidor iniciará en `http://localhost:8080`

## 📦 Dependencias Principales

- Spring Boot 3.5.7
- Spring Data JPA
- Spring Security
- MySQL Connector
- JWT (jjwt 0.12.3)
- SpringDoc OpenAPI (Swagger)

## 🔐 Usuario Administrador

**Credenciales:**
- Correo: `admin2@gmail.com`
- Contraseña: `admin123`

Para crear el admin, accede a `/test/create-admin` o usa el frontend en `/SeedAdmin`.

## 📡 Endpoints

- **Swagger UI:** `http://localhost:8080/swagger-ui.html`
- **API Base:** `http://localhost:8080`

### Principales:
- `POST /usuario/login` - Login (devuelve JWT)
- `POST /usuario` - Registro
- `GET /api/productos` - Listar productos
- `GET /api/mensajes/conversaciones` - Conversaciones (requiere JWT)
- `GET /api/ventas` - Ventas (solo admin)

## ⚙️ Configuración

Editar `src/main/resources/application.properties`:

```properties
server.port=8080
spring.datasource.url=jdbc:mysql://localhost:3306/tortas_db
spring.datasource.username=root
spring.datasource.password=
jwt.secret=ZukarSecretKeyForJWTTokenGeneration2024MustBeAtLeast256BitsLong
jwt.expiration=86400000
```

## 🗂️ Estructura

```
src/main/java/com/example/tortas_backend/
├── config/      # Security, CORS, JWT
├── controller/  # REST Controllers
├── dto/         # Data Transfer Objects
├── model/       # Entidades JPA
├── repository/  # Repositorios
├── service/     # Lógica de negocio
└── util/        # Utilidades (JWT, Security)
```

