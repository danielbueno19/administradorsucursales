# Administrador de Franquicias

API reactiva para administrar franquicias, sucursales y productos. Construida con Spring Boot 3, WebFlux y MongoDB.

## Stack

- Java 17
- Spring Boot 3.4.5 (WebFlux — programación reactiva y funcional)
- Spring Data Reactive MongoDB
- MongoDB Atlas (nube)
- Docker + Docker Compose
- Terraform (infraestructura como código — MongoDB Atlas)
- Railway (despliegue en la nube)

## URL de producción

```
https://administradorsucursales-production.up.railway.app
```

---

## Correr localmente

### Opción A — Con Docker

Requisitos: Docker y Docker Compose instalados.

```bash
git clone https://github.com/danielbueno19/administradorsucursales.git
cd administradorsucursales
docker compose up --build
```

La API queda disponible en `http://localhost:8080`.


### Opción B — Sin Docker

Requisitos: Java 17, Maven y MongoDB corriendo en `localhost:27017`.

```bash
./mvnw spring-boot:run
```

---

## Infraestructura con Terraform (MongoDB Atlas)

El directorio `terraform/` contiene la configuración para aprovisionar el cluster de MongoDB Atlas.

```bash
cd terraform
cp terraform.tfvars.claves terraform.tfvars
# Editar terraform.tfvars con las credenciales
terraform init
terraform apply
```

Variables requeridas en `terraform.tfvars`:

| Variable | Descripción |
|---|---|
| `atlas_public_key` | API Key pública de MongoDB Atlas |
| `atlas_private_key` | API Key privada de MongoDB Atlas |
| `atlas_org_id` | ID de la organización en Atlas |
| `db_password` | Password del usuario de base de datos |
| `mongodb_uri` | Connection string completo para la app |

---

## Endpoints

Base URL local: `http://localhost:8080`
Base URL producción: `https://administradorsucursales-production.up.railway.app`

### Franquicias

| Método | Endpoint | Descripción | Body |
|---|---|---|---|
| `POST` | `/franquicias` | Agregar franquicia | `{"nombre": "string"}` |
| `PATCH` | `/franquicias/{franquiciaId}/nombre` | Actualizar nombre | `{"nombre": "string"}` |

### Sucursales

| Método | Endpoint | Descripción | Body |
|---|---|---|---|
| `POST` | `/franquicias/{franquiciaId}/sucursales` | Agregar sucursal | `{"nombre": "string"}` |
| `PATCH` | `/franquicias/{franquiciaId}/sucursales/nombre` | Actualizar nombre | `{"nombreActual": "string", "nuevoNombre": "string"}` |

### Productos

| Método | Endpoint | Descripción | Body |
|---|---|---|---|
| `POST` | `/franquicias/{franquiciaId}/sucursales/{nombreSucursal}/productos` | Agregar producto | `{"nombre": "string", "stock": 0}` |
| `DELETE` | `/franquicias/{franquiciaId}/sucursales/{nombreSucursal}/productos/{nombreProducto}` | Eliminar producto | — |
| `PATCH` | `/franquicias/{franquiciaId}/sucursales/{nombreSucursal}/productos/{nombreProducto}/stock` | Modificar stock | `{"stock": 0}` |
| `PATCH` | `/franquicias/{franquiciaId}/sucursales/{nombreSucursal}/productos/nombre` | Actualizar nombre | `{"nombreActual": "string", "nuevoNombre": "string"}` |

### Consultas

| Método | Endpoint | Descripción |
|---|---|---|
| `GET` | `/franquicias/{franquiciaId}/productos/max-stock` | Producto con más stock por sucursal |

#### Ejemplo de respuesta `/productos/max-stock`

```json
[
  {
    "sucursal": "Sucursal Norte",
    "producto": "Pollo Frito",
    "stock": 150
  }
]
```

---

## Estructura del proyecto

```
src/main/java/com/administradorsucursales/
├── model/          # Documentos MongoDB (Franquicia, Sucursal, Producto)
├── repository/     # FranquiciaRepository (ReactiveMongoRepository)
├── service/        # Lógica de negocio reactiva
├── handler/        # Manejo de requests/responses (WebFlux funcional)
├── router/         # Definición de rutas HTTP
├── dto/            # Objetos de entrada y salida
└── exception/      # Manejador global de errores
terraform/          # Infraestructura como código (MongoDB Atlas)
```

---

## Decisiones de diseño

- **Modelo embebido**: `Sucursal` y `Producto` están embebidos dentro de `Franquicia` en un solo documento MongoDB. Esto elimina joins y simplifica las operaciones reactivas a `findById → mutación → save`.
- **WebFlux funcional**: Se usa el estilo Handler + Router en lugar de `@RestController`, haciendo uso de programación funcional y reactiva.
- **Perfiles**: `dev` para local (MongoDB en `localhost`), `prod` para nube (MongoDB Atlas via `MONGODB_URI`).
