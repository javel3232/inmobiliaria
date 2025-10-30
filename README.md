# API Inmobiliaria

API REST para gestión de propiedades inmobiliarias desarrollada con Spring Boot.

## Características

- CRUD completo para todas las entidades
- Arquitectura en capas (Controller, Service, Repository, Model, DTO)
- Validación de datos con Jakarta Validation
- Manejo global de errores
- Base de datos MySQL
- Documentación de endpoints

## Entidades

- **Property**: Propiedades inmobiliarias
- **Client**: Clientes compradores/arrendatarios
- **Owner**: Propietarios de inmuebles
- **Agent**: Agentes inmobiliarios
- **Contract**: Contratos de compra/arriendo
- **Payment**: Pagos de contratos

## Configuración

### Base de Datos
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/inmobiliaria
spring.datasource.username=root
spring.datasource.password=root
```

### Ejecutar la aplicación
```bash
./gradlew bootRun
```

## Endpoints API

### Propiedades (/api/properties)

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/properties` | Listar todas las propiedades |
| GET | `/api/properties/{id}` | Obtener propiedad por ID |
| POST | `/api/properties` | Crear nueva propiedad |
| PUT | `/api/properties/{id}` | Actualizar propiedad |
| DELETE | `/api/properties/{id}` | Eliminar propiedad |
| GET | `/api/properties/status/{status}` | Filtrar por estado |
| GET | `/api/properties/type/{type}` | Filtrar por tipo |

### Clientes (/api/clients)

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/clients` | Listar todos los clientes |
| GET | `/api/clients/{id}` | Obtener cliente por ID |
| POST | `/api/clients` | Crear nuevo cliente |
| PUT | `/api/clients/{id}` | Actualizar cliente |
| DELETE | `/api/clients/{id}` | Eliminar cliente |

### Propietarios (/api/owners)

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/owners` | Listar todos los propietarios |
| GET | `/api/owners/{id}` | Obtener propietario por ID |
| POST | `/api/owners` | Crear nuevo propietario |
| PUT | `/api/owners/{id}` | Actualizar propietario |
| DELETE | `/api/owners/{id}` | Eliminar propietario |

## Ejemplos de Uso

### Crear Propiedad
```json
POST /api/properties
{
  "code": "PROP001",
  "address": "Calle 123 #45-67",
  "city": "Bogotá",
  "type": "Casa",
  "areaM2": 120.5,
  "price": 250000000.0,
  "status": "Disponible",
  "description": "Casa de dos pisos con jardín",
  "ownerId": 1,
  "agentId": 1
}
```

### Crear Cliente
```json
POST /api/clients
{
  "name": "Juan",
  "lastName": "Pérez",
  "document": "12345678",
  "email": "juan.perez@email.com",
  "phone": "3001234567",
  "address": "Carrera 10 #20-30"
}
```

## Validaciones

- Campos obligatorios marcados con `@NotNull` y `@NotBlank`
- Validación de formato de email
- Validación de patrones para tipos y estados
- Validación de rangos numéricos
- Validación de longitud de campos

## Manejo de Errores

- **404**: Recurso no encontrado
- **409**: Recurso duplicado
- **400**: Error de validación
- **500**: Error interno del servidor

## Códigos de Respuesta HTTP

- **200**: OK - Operación exitosa
- **201**: Created - Recurso creado exitosamente
- **204**: No Content - Eliminación exitosa
- **400**: Bad Request - Datos inválidos
- **404**: Not Found - Recurso no encontrado
- **409**: Conflict - Recurso duplicado
- **500**: Internal Server Error - Error del servidor