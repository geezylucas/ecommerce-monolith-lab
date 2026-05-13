# 🛠 Lab: Descomposición de Monolito a Microservicios

## Módulo 3 — Arquitecturas Backend a Gran Escala con Java — Código Facilito

---

## Objetivos del Lab

Al finalizar este lab habrás:

1. Analizado un monolito Spring Boot e identificado sus Bounded Contexts
2. Implementado un microservicio `catalog-service` con API REST (OpenAPI 3)
3. Implementado un microservicio `order-service` que se comunica con `catalog-service` vía **gRPC**
4. Levantado todo el sistema con Docker Compose

---

## Prerrequisitos

| Herramienta             | Versión mínima |
|-------------------------|----------------|
| Java (JDK)              | 21             |
| Maven                   | 3.9+           |
| Docker & Docker Compose | Docker 24+     |
| Git                     | 2.x            |

---

## Estructura del Repositorio

```
ecommerce-microservices-lab/
├── README.md
├── docker-compose.yml          ← Levanta PostgreSQL + Redis
├── docs/
│   ├── openapi/
│   │   └── catalog-api.yaml   ← Contrato REST del CatalogService
│   └── proto/
│       └── catalog.proto      ← Contrato gRPC del CatalogService
├── monolith/                  ← Aplicación original (ANALIZAR)
│   └── src/main/java/com/codigofacilito/ecommerce/
│       ├── catalog/
│       ├── orders/
│       ├── users/
│       ├── payments/
│       └── shared/
├── catalog-service/           ← Microservicio a implementar (Ejercicio 2)
│   └── src/main/java/com/codigofacilito/catalog/
└── order-service/             ← Microservicio a implementar (Ejercicio 3)
    └── src/main/java/com/codigofacilito/orders/
```

---

## Paso 1 — Setup

```bash
# 1. Clonar el repositorio
git clone https://github.com/geezylucas/ecommerce-microservices-lab
cd ecommerce-microservices-lab

# 2. Levantar infraestructura
docker-compose up -d

# 3. Verificar que PostgreSQL está corriendo
docker-compose ps
```

---

## Analizar el Monolito (15 min)

Abre `monolith/src/main/java/com/codigofacilito/ecommerce/` y responde:

1. ¿Cuántos packages/dominios distintos identificas?
2. En `OrderService.java`, ¿qué responsabilidades mezcla?
3. ¿Cuántas tablas de base de datos comparten los diferentes dominios?
4. ¿Identificas algún antipatrón de los discutidos en clase?

**Pista:** busca las clases que terminan en `Service` y observa de cuántos repositories dependen.

### Para correr el microservicio catalog-service:

```bash
cd catalog-service
./mvnw spring-boot:run
# Disponible en http://localhost:8081
# Swagger UI: http://localhost:8081/swagger-ui.html
```

### Para probar:

```bash
curl -s curl http://localhost:8081/products/prod-1 | python3 -m json.tool
```

---

### Para correr ambos microservicios:

```bash
# Terminal 1
cd catalog-service && ./mvnw spring-boot:run

# Terminal 2
cd order-service && ./mvnw spring-boot:run
# Disponible en http://localhost:8082
```

### Para probar:

```bash
curl -X POST http://localhost:8082/orders \
  -H "Content-Type: application/json" \
  -d '{"customerId": "cust-1", "productId": "prod-1", "quantity": 2}'
  
curl -s 'http://localhost:8082/orders?customerId=cust-1' | python3 -m json.tool
```

---

## Recursos adicionales

- [OpenAPI Specification](https://spec.openapis.org/oas/v3.0.3)
- [gRPC Java Quickstart](https://grpc.io/docs/languages/java/quickstart/)
- [Spring Boot + gRPC](https://yidongnan.github.io/grpc-spring-boot-starter/)
- [springdoc-openapi](https://springdoc.org/)

---

# 🛠 Lab: Checkout Saga con Kafka Choreography

## Módulo 4 — Comunicación entre Servicios Sync/Async — Código Facilito

> **Prerequisito:** Lab del Módulo 3 completado (este mismo proyecto).
> El Módulo 4 extiende `catalog-service` y `order-service` con comunicación
> asíncrona via **Apache Kafka 4.2** usando el patrón **Choreography Saga**.

---

## Arquitectura del Lab (Módulo 4)

```
order-service  ─── order.placed ──────────────►  payment-service (bonus)
     ▲                                                    │
     │          ◄─── payment.failed ──────────────────────┤
     │                                                    │
     └── cancel order (Ejercicio 3)            payment.approved ──► shipping-service (bonus)

catalog-service ─── inventory.reserved ──────►  (consumidores futuros)

Topics Kafka:
  order.placed          (partitions: 3, key: orderId)  ← OrderService publica
  payment.approved      (partitions: 3, key: orderId)  ← PaymentService publica
  payment.failed        (partitions: 3, key: orderId)  ← PaymentService publica
  inventory.reserved    (partitions: 3, key: orderId)  ← CatalogService publica
```

---

## Setup Módulo 4

```bash
# 1. Bajar el stack del Módulo 3 si está corriendo
docker-compose down

# 2. Levantar stack completo (PostgreSQL + Redis + Kafka 4.2 + Kafbat UI)
docker-compose up -d

# 3. Verificar que Kafka está listo
docker logs ecommerce-kafka-init
# Debe mostrar: "Kafka topics created successfully"

# 4. Abrir Kafbat UI (fork activo de kafka-ui, sin CVE)
open http://localhost:8080
```

---

## Ejercicio 1 — CatalogService publica inventory.reserved (15 min)

**Archivo:** `catalog-service/.../infrastructure/kafka/CatalogEventProducer.java`

Implementa `publishInventoryReserved()`. Ya está wired: se invoca automáticamente
desde `CatalogGrpcAdapter.reserveStock()` cuando el stock se reserva con éxito.

```bash
cd catalog-service && ./mvnw spring-boot:run
# Puerto: 8081  |  gRPC: 9091

# Verificar en Kafbat UI: topic inventory.reserved
```

---

## Ejercicio 2 — OrderService publica order.placed (15 min)

**Archivo:** `order-service/.../infrastructure/kafka/OrderEventProducer.java`

Implementa `publishOrderPlaced()`. Ya está wired: se invoca desde
`OrderApplicationService.createOrder()` después de persistir la orden.

```bash
cd order-service && ./mvnw spring-boot:run
# Puerto: 8082

# Probar el flujo completo:
curl -X POST http://localhost:8082/orders \
  -H "Content-Type: application/json" \
  -d '{"customerId": "cust-1", "productId": "prod-1", "quantity": 2}'

# Verificar en Kafbat UI: topics order.placed e inventory.reserved
```

---

## Ejercicio 3 — OrderService cancela la orden si payment.failed (15 min)

**Archivo:** `order-service/.../infrastructure/kafka/OrderEventConsumer.java`

Implementa `onPaymentFailed()` — la compensación de la Choreography Saga.

```bash
# Para probar: publica manualmente un payment.failed en Kafbat UI
# Topic: payment.failed
# Key: el orderId de una orden existente
# Payload:
{
  "eventId": "test-evt-001",
  "orderId": "<el-order-id-del-curl>",
  "reason": "INSUFFICIENT_FUNDS",
  "occurredAt": "2026-01-15T10:30:00Z"
}

# Verificar: GET /orders/{id} debe mostrar status: "CANCELLED"
curl http://localhost:8082/orders/<order-id>
```

---

## Solución de referencia

Todos los TODOs resueltos están en `docs/events/SOLUTION_REFERENCE.java`.
NOTA: el método `cancel()` ya fue agregado al domain model `Order.java`.
