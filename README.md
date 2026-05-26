# eCommerce Microservices — Enterprise DevOps Project

> Java 21 · Spring Boot 3 · Next.js 14 · PostgreSQL · MongoDB · Redis · Kafka · Docker · Kubernetes · Jenkins · Terraform · AWS EKS

## Services
| Service | Port | DB |
|---|---|---|
| api-gateway | 8080 | Redis |
| auth-service | 8081 | PostgreSQL |
| user-service | 8082 | PostgreSQL |
| product-service | 8083 | MongoDB |
| cart-service | 8084 | Redis |
| order-service | 8085 | PostgreSQL |
| payment-service | 8086 | PostgreSQL |
| inventory-service | 8087 | PostgreSQL |
| notification-service | 8088 | Kafka |
| shipping-service | 8089 | MongoDB |

## Quick Start
```bash
docker-compose up -d
```
