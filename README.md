# 🎮 Tibia Merchants API

Una API REST potente para acceder a datos de TibiaWiki. Proporciona información sobre ítems, NPCs, hechizos, vocaciones, bendiciones, emboscadas y más del juego Tibia.

## 📋 Tabla de Contenidos

- [Descripción](#descripción)
- [Características](#características)
- [Tecnologías](#tecnologías)
- [Requisitos](#requisitos)
- [Instalación](#instalación)
- [Configuración](#configuración)
- [Autenticación](#autenticación)
- [Endpoints](#endpoints)
- [Ejemplos de Uso](#ejemplos-de-uso)
- [Manejo de Errores](#manejo-de-errores)
- [Desarrollo](#desarrollo)
- [Contribuciones](#contribuciones)
- [Licencia](#licencia)

## 📝 Descripción

**Tibia Merchants API** es una API REST desarrollada en **Kotlin** con **Spring Boot** que expone datos del juego Tibia procedentes de TibiaWiki. La API está optimizada con corrutinas, soporta autenticación JWT y proporciona respuestas estructuradas con manejo robusto de errores.

### Casos de Uso

- 📊 Obtener información de ítems y su categorización
- 🧙 Consultar hechizos disponibles para cada vocación
- 👥 Buscar información de NPCs y sus ofertas de compra/venta
- 🎯 Explorar vocaciones y sus características
- ✨ Consultar bendiciones del juego
- ⚔️ Listar armas y equipamiento
- 🔮 Obtener información sobre emboscadas (embuinments)

## ✨ Características

- ✅ API REST moderna y bien documentada
- 🔐 Autenticación basada en JWT
- ⚡ Operaciones asincrónicas con corrutinas de Kotlin
- 🏗️ Arquitectura limpia con patrón Clean Architecture (Use Cases)
- 🧹 Validación de esquemas JSON
- 📦 Inyección de dependencias nativa de Spring (constructor injection)
- 🐳 Dockerizado para fácil despliegue
- 📊 Logging detallado con Log4j2
- 🛡️ Spring Security integrado

## 🛠️ Tecnologías

### Backend
- **Kotlin** 1.9.24 - Lenguaje principal
- **Spring Boot** 3.2.8 - Framework web
- **Spring WebFlux** - Programación reactiva
- **Spring Security** - Autenticación y autorización

### Librerías
- **JWT (JJWT)** 0.13.0 - Generación y validación de tokens
- **JSoup** 1.16.1 - Parsing de HTML (web scraping)
- **Kotlinx Coroutines** 1.6.4 - Programación asincrónica
- **JSON Schema Validator** 1.5.8 - Validación de schemas

### DevOps
- **Docker** - Containerización
- **Gradle** - Sistema de construcción
- **Java 17** - JDK

## 🖥️ Requisitos

### Mínimos
- Java 17+
- 256 MB RAM
- 50 MB espacio en disco

### Desarrollo
- Java Development Kit (JDK) 17+
- Gradle 8.0+
- IDE: IntelliJ IDEA o Android Studio (recomendado)

### Producción
- Docker & Docker Compose
- 512 MB RAM mínimo
- 100 MB espacio en disco

## 🚀 Instalación

### Opción 1: Desde Código Fuente

```bash
# 1. Clonar el repositorio
git clone https://github.com/MiguelJeronimo/tibia-merchants-api.git
cd tibia-merchants-api

# 2. Compilar la aplicación
./gradlew clean build -x test

# 3. Ejecutar la aplicación
./gradlew bootRun

# La API estará disponible en: http://localhost:8080
```

### Opción 2: Con Docker

```bash
# 1. Construir la imagen
docker build -t tibia-merchants-api:latest .

# 2. Ejecutar el contenedor
docker run -d \
  -p 8080:8080 \
  --name tibia-api \
  tibia-merchants-api:latest

# 3. Verificar que está corriendo
curl http://localhost:8080/api/v1/items
```

### Opción 3: Docker Compose

```bash
# Crear un archivo docker-compose.yml (ver ejemplo abajo)
# Ejecutar
docker-compose up -d

# Ver logs
docker-compose logs -f tibia-merchants-api
```

#### Ejemplo docker-compose.yml
```yaml
version: '3.8'
services:
  tibia-merchants-api:
    build: .
    container_name: tibia-merchants-api
    ports:
      - "8080:8080"
    environment:
      - JAVA_OPTS=-Xms256m -Xmx512m
    restart: unless-stopped
```

## ⚙️ Configuración

### Variables de Entorno

```bash
# Java Options (opcional)
export JAVA_OPTS="-Xms256m -Xmx512m"

# Puerto de la aplicación (por defecto: 8080)
export SERVER_PORT=8080

# Nivel de logging (DEBUG, INFO, WARN, ERROR)
export LOG_LEVEL=INFO

# Tibia Trade (OBLIGATORIAS: la app no arranca si falta alguna)
export url_trade=...               # URL base de la API de Tibia Trade
export url_trade_img=...           # prefijo de imágenes de ítems
export url_trade_house_img=...     # prefijo de imágenes de casas
export url_trade_house_screens=... # prefijo de screenshots de casas

# Secreto JWT (opcional en local, obligatorio en producción)
export secret=...
```

### Archivo application.properties

Crea `src/main/resources/application.properties`:

```properties
# Server
server.port=8080
server.servlet.context-path=/

# Logging
logging.level.root=INFO
logging.level.com.miguel.tibia_merchants_api=DEBUG

# Security
security.jwt.secret=tu-clave-secreta-super-segura-aqui
security.jwt.expiration=86400000

# SpringBoot
spring.application.name=tibia-merchants-api
```

## 🔐 Autenticación

La API utiliza **JWT (JSON Web Tokens)** para autenticación.

### Generar un Token

**Endpoint:**
```
POST /auth/token
```

**Request Body:**
```json
{
  "username": "tu_usuario",
  "password": "tu_contraseña"
}
```

**Response (201 Created):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "expiresIn": 86400
}
```

### Usar el Token

Incluye el token en el header `Authorization` con el prefijo `Bearer `:

```bash
curl -H "Authorization: Bearer tu-token-jwt" \
  http://localhost:8080/api/v1/items
```

O en headers HTTP:
```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

## 📡 Endpoints

### 1. Items 📦

#### Obtener todos los ítems
```
GET /api/v1/items
```

**Description:** Devuelve la lista completa de todos los ítems disponibles en Tibia.

**Response (200 OK):**
```json
{
  "statusCode": 200,
  "data": [
    {
      "id": 1,
      "name": "Iron Ore",
      "type": "ore",
      "value": 50,
      "weight": 10.5
    },
    {
      "id": 2,
      "name": "Gold Coin",
      "type": "currency",
      "value": 1,
      "weight": 0.01
    }
  ]
}
```

#### Obtener ítem específico
```
GET /api/v1/item/{name}
```

**Parameters:**
| Nombre | Tipo | Requerido | Descripción |
|--------|------|-----------|-------------|
| name | string | ✅ | Nombre del ítem a buscar |

**Example:**
```bash
curl http://localhost:8080/api/v1/item/iron-ore
```

**Response (200 OK):**
```json
{
  "statusCode": 200,
  "data": {
    "id": 1,
    "name": "Iron Ore",
    "description": "A valuable ore used for crafting",
    "type": "ore",
    "value": 50,
    "weight": 10.5,
    "rarity": "common"
  }
}
```

#### Buscar ítems por tipo
```
POST /api/v1/items/type/
Content-Type: application/json
```

**Request Body:**
```json
{
  "title": "ore",
  "name": "iron-ore"
}
```

**Parameters:**
| Nombre | Tipo | Requerido | Descripción |
|--------|------|-----------|-------------|
| title | string | ✅ | Categoría del ítem |
| name | string | ✅ | Nombre específico del ítem |

**Response (200 OK):**
```json
{
  "statusCode": 200,
  "data": [
    {
      "id": 1,
      "name": "Iron Ore",
      "type": "ore",
      "value": 50
    }
  ]
}
```

---

### 2. Armas ⚔️

#### Obtener todas las armas
```
GET /api/v1/weapons
```

**Description:** Devuelve la lista completa de todas las armas disponibles.

**Response (200 OK):**
```json
{
  "statusCode": 200,
  "data": [
    {
      "id": 1,
      "name": "Iron Sword",
      "damage": 15,
      "type": "melee",
      "value": 100,
      "requiredLevel": 5
    }
  ]
}
```

---

### 3. Catálogo 📚

#### Obtener catálogo
```
GET /api/v1/catalog
```

**Description:** Devuelve el catálogo completo de items y productos.

**Response (200 OK):**
```json
{
  "statusCode": 200,
  "data": {
    "categories": [
      "ore",
      "weapons",
      "armor",
      "potions"
    ],
    "items": 500
  }
}
```

---

### 4. Hechizos 🧙

#### Obtener todos los hechizos
```
GET /api/v1/spells
```

**Description:** Devuelve la lista completa de hechizos disponibles.

**Response (200 OK):**
```json
{
  "statusCode": 200,
  "data": [
    {
      "id": 1,
      "name": "Light Magic Missile",
      "vocations": ["sorcerer", "master sorcerer"],
      "manaCost": 20,
      "level": 4,
      "description": "Releases energy to a distance foe."
    }
  ]
}
```

---

### 5. Vocaciones 🎭

#### Obtener todas las vocaciones
```
GET /api/v1/vocations
```

**Description:** Devuelve la lista completa de vocaciones (clases) disponibles.

**Response (200 OK):**
```json
{
  "statusCode": 200,
  "data": [
    {
      "id": 1,
      "name": "Sorcerer",
      "description": "Magic user focused on destruction",
      "manaMultiplier": 3,
      "healthMultiplier": 1
    }
  ]
}
```

#### Obtener vocación específica
```
GET /api/v1/vocation/{vocation}
```

**Parameters:**
| Nombre | Tipo | Requerido | Descripción |
|--------|------|-----------|-------------|
| vocation | string | ✅ | Nombre de la vocación |

**Example:**
```bash
curl http://localhost:8080/api/v1/vocation/sorcerer
```

**Response (200 OK):**
```json
{
  "statusCode": 200,
  "data": {
    "id": 1,
    "name": "Sorcerer",
    "description": "Magic user focused on destruction spells",
    "startingHealth": 150,
    "startingMana": 250,
    "skills": ["magic level", "distance fighting"]
  }
}
```

---

### 6. Bendiciones ✨

#### Obtener todas las bendiciones
```
GET /api/v1/blessings
```

**Description:** Devuelve la lista completa de bendiciones disponibles.

**Response (200 OK):**
```json
{
  "statusCode": 200,
  "data": [
    {
      "id": 1,
      "name": "Blessing of the Wisemen",
      "cost": 2000,
      "effect": "Protects against mana drain",
      "type": "protective"
    }
  ]
}
```

---

### 7. NPCs 👥

#### Obtener información de NPC
```
GET /api/v1/npc/{name}
```

**Parameters:**
| Nombre | Tipo | Requerido | Descripción |
|--------|------|-----------|-------------|
| name | string | ✅ | Nombre del NPC |

**Example:**
```bash
curl http://localhost:8080/api/v1/npc/rashid
```

**Response (200 OK):**
```json
{
  "statusCode": 200,
  "data": {
    "name": "Rashid",
    "city": "Traveling",
    "location": "Various cities",
    "buys": [
      "iron ore",
      "gold coin"
    ],
    "sells": [
      "health potion",
      "mana potion"
    ]
  }
}
```

#### Obtener NPC con ruta alternativa
```
GET /api/v1/npcs/{name}
```

**Parameters:**
| Nombre | Tipo | Requerido | Descripción |
|--------|------|-----------|-------------|
| name | string | ✅ | Nombre del NPC |

**Response:** Misma estructura que el endpoint anterior.

---

### 8. Emboscadas/Embuinments 🔮

#### Obtener todas las emboscadas
```
GET /api/v1/embuinments
```

**Description:** Devuelve la lista completa de emboscadas disponibles (modificadores de ítems).

**Response (200 OK):**
```json
{
  "statusCode": 200,
  "data": [
    {
      "id": 1,
      "name": "Burning Embuinment",
      "effect": "+5 fire damage",
      "level": 10,
      "rarity": "common"
    }
  ]
}
```

---

### 9. Autenticación 🔐

#### Generar Token JWT
```
POST /auth/token
Content-Type: application/json
```

**Request Body:**
```json
{
  "username": "usuario",
  "password": "contraseña"
}
```

**Response (201 Created):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "expiresIn": 86400,
  "tokenType": "Bearer"
}
```

---

## 📊 Modelos de Datos

### Response Model
```json
{
  "statusCode": 200,
  "data": { /* datos específicos */ }
}
```

### Error Model
```json
{
  "statusCode": 400,
  "message": "Error getting item information"
}
```

### Token Model
```json
{
  "username": "string",
  "password": "string"
}
```

---

## 📚 Ejemplos de Uso

### Ejemplo 1: Obtener todos los ítems

```bash
curl -X GET http://localhost:8080/api/v1/items \
  -H "Content-Type: application/json"
```

### Ejemplo 2: Buscar un ítem específico

```bash
curl -X GET http://localhost:8080/api/v1/item/iron-sword \
  -H "Content-Type: application/json"
```

### Ejemplo 3: Buscar ítems por tipo

```bash
curl -X POST http://localhost:8080/api/v1/items/type/ \
  -H "Content-Type: application/json" \
  -d '{
    "title": "weapons",
    "name": "sword"
  }'
```

### Ejemplo 4: Obtener información de un NPC

```bash
curl -X GET http://localhost:8080/api/v1/npc/rashid \
  -H "Content-Type: application/json"
```

### Ejemplo 5: Con autenticación JWT

```bash
# 1. Generar token
TOKEN=$(curl -X POST http://localhost:8080/auth/token \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}' \
  | jq -r '.token')

# 2. Usar token en solicitud
curl -X GET http://localhost:8080/api/v1/vocations \
  -H "Authorization: Bearer $TOKEN"
```

---

## ❌ Manejo de Errores

La API devuelve códigos de estado HTTP estándar:

| Código | Significado | Ejemplo |
|--------|-------------|---------|
| **200** | OK | Solicitud exitosa |
| **201** | Created | Recurso creado |
| **400** | Bad Request | Datos inválidos |
| **401** | Unauthorized | Token inválido o expirado |
| **403** | Forbidden | Sin permisos |
| **404** | Not Found | Recurso no encontrado |
| **500** | Internal Server Error | Error del servidor |

### Respuesta de Error Ejemplo

```json
{
  "statusCode": 400,
  "message": "Error getting item information"
}
```

### Respuesta de Error Fatal

```json
{
  "statusCode": 500,
  "message": "Fatal Error, contact to support"
}
```

---

## 🔨 Desarrollo

### Estructura del Proyecto

```
tibia-merchants-api/
├── src/
│   ├── main/
│   │   ├── kotlin/com/miguel/tibia_merchants_api/
│   │   │   ├── domain/               # Núcleo: sin dependencias de Spring ni de red
│   │   │   │   ├── model/            # Entidades
│   │   │   │   ├── repository/       # Contratos (interfaces) de repositorios
│   │   │   │   ├── usecase/          # Casos de uso
│   │   │   │   └── exception/        # Errores de dominio
│   │   │   ├── data/                 # Implementaciones (@Repository)
│   │   │   │   ├── repository/       # Implementaciones de los contratos del dominio
│   │   │   │   ├── remote/wiki/      # Cliente MediaWiki (WebClient)
│   │   │   │   ├── remote/trade/     # Tibia Trade: DTOs, params, propiedades
│   │   │   │   ├── scraper/          # Scrapers Jsoup de TibiaWiki
│   │   │   │   └── mapper/           # DTO -> dominio
│   │   │   ├── presentation/
│   │   │   │   ├── controller/       # Controladores REST
│   │   │   │   ├── model/            # Response / Errors / requests
│   │   │   │   ├── error/            # @RestControllerAdvice centralizado
│   │   │   │   └── validation/       # Validación JSON Schema
│   │   │   ├── config/               # Beans: WebClients, casos de uso, dispatchers
│   │   │   ├── security/             # Configuración de seguridad (JWT)
│   │   │   └── utils/                # Utilidades
│   │   ├── resources/
│   │   │   ├── application.properties
│   │   │   └── schemas/              # Schemas JSON
│   │   └── TibiaMerchantsApiApplication.kt
│   └── test/                         # Pruebas
├── gradle/
├── build.gradle.kts                  # Dependencias
├── settings.gradle.kts
├── Dockerfile
├── docker-compose.yml
└── README.md
```

### Compilación

```bash
# Build sin tests
./gradlew build -x test

# Build con tests
./gradlew build

# Generar JAR ejecutable
./gradlew bootJar
```

### Pruebas

```bash
# Ejecutar todas las pruebas
./gradlew test

# Ejecutar pruebas específicas
./gradlew test --tests com.miguel.tibia_merchants_api.controllers.*

# Con cobertura
./gradlew test jacocoTestReport
```

### Ejecutar en Desarrollo

```bash
# Modo desarrollo con hot reload
./gradlew bootRun

# Con argumentos
./gradlew bootRun --args='--server.port=9090'
```

---

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Para contribuir:

1. **Fork** el proyecto
2. **Crea** una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. **Commit** tus cambios (`git commit -m 'Add AmazingFeature'`)
4. **Push** a la rama (`git push origin feature/AmazingFeature`)
5. **Abre** un Pull Request

### Estándares de Código

- Usar Kotlin idiomático
- Seguir convenciones de nombres de Spring Boot
- Documentar funciones públicas
- Agregar tests para nuevas funcionalidades
- Usar corrutinas suspend para operaciones asincrónicas

---

## 🐛 Reporte de Problemas

Si encuentras un bug:

1. Abre un [Issue en GitHub](https://github.com/MiguelJeronimo/tibia-merchants-api/issues)
2. Describe el problema con claridad
3. Incluye:
   - Versión de la API
   - Pasos para reproducir
   - Comportamiento esperado vs actual
   - Logs de error

---

## 📝 Licencia

Este proyecto está bajo licencia **MIT** - ver archivo [LICENSE](./LICENSE) para más detalles.

```
MIT License

Copyright (c) 2024 Miguel Jerónimo

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.
```

---

## 👤 Autor

**Miguel Jerónimo**

- 🔗 GitHub: [@MiguelJeronimo](https://github.com/MiguelJeronimo)
- 📧 Email: [tu-email@example.com]
- 💼 LinkedIn: [Tu LinkedIn]

---

## 🔗 Enlaces Útiles

- [Documentación de Spring Boot](https://spring.io/projects/spring-boot)
- [Kotlin Documentation](https://kotlinlang.org/docs/)
- [TibiaWiki](https://tibia.fandom.com/wiki/Tibia_Wiki)
- [API REST Best Practices](https://restfulapi.net/)

---

## 📊 Estado del Proyecto

- ✅ Endpoints principales implementados
- ✅ Autenticación JWT
- ✅ Docker support
- 🔄 Optimizaciones de rendimiento en progreso
- 🔲 Caché Redis (planeado)
- 🔲 GraphQL API (planeado)

---

**Última actualización:** Junio 2026

**Versión actual:** 0.0.1-SNAPSHOT

Para más información, visita el [repositorio en GitHub](https://github.com/MiguelJeronimo/tibia-merchants-api)
