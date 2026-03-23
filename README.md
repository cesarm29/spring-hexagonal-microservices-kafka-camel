# Microservicios con Spring Boot, Arquitectura Hexagonal, Kafka y Camel

Este proyecto contiene dos microservicios: `producer-service` y `consumer-service`, implementados con Spring Boot siguiendo la arquitectura hexagonal. Utilizan Apache Kafka para mensajería asíncrona y Apache Camel para la integración y enrutamiento de mensajes.

## Arquitectura

Cada microservicio sigue la arquitectura hexagonal (puertos y adaptadores):

- **Domain**: Contiene los modelos de dominio y puertos (interfaces).
- **Application**: Contiene la lógica de negocio y servicios de aplicación.
- **Infrastructure**: Contiene los adaptadores para externos (REST, Kafka, Camel).

## Servicios

### Producer Service
- Puerto: 8081
- Endpoint: POST /orders - Crea una orden y la envía a Kafka vía Camel.

### Consumer Service
- Puerto: 8082
- Consume mensajes de Kafka vía Camel y procesa las órdenes.

## Requisitos

- Java 17
- Maven
- Docker y Docker Compose (para ejecutar con Kafka)

## Ejecución

1. Construir los JARs:
   ```
   cd producer-service
   mvn clean package -DskipTests
   cd ../consumer-service
   mvn clean package -DskipTests
   ```

2. Ejecutar con Docker Compose:
   ```
   docker-compose up --build
   ```

Esto iniciará Zookeeper, Kafka, y los dos servicios.

## Prueba

Enviar una orden al producer:
```
curl -X POST http://localhost:8081/orders -H "Content-Type: application/json" -d '{"id":"1","product":"Laptop","quantity":1}'
```

El consumer debería procesar la orden y mostrar en logs.

## Despliegue en la Nube

Para desplegar en la nube (ej. AWS, GCP, Azure):

1. Construir imágenes Docker.
2. Usar Kubernetes con manifests para los servicios, Kafka (o managed Kafka como MSK, Confluent Cloud).
3. Configurar variables de entorno para brokers de Kafka.

Ejemplo de deployment YAML para Kubernetes incluido en `k8s/` (no implementado aún).