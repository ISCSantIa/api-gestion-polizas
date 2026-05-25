# API de Gestión de Pólizas

## 📋 Descripción
API REST para la gestión de pólizas de seguros con validaciones de negocio, seguridad por API Key y mock de integración con sistema core.

## 🛠️ Tecnologías Utilizadas
- Java 14
- Spring Boot 4.0.6
- Spring Data JPA
- H2 Database (Base de datos en memoria)
- Lombok
- Maven

## 📦 Instalación y Ejecución

```bash
# Compilar el proyecto
mvn clean install

# Ejecutar la aplicación
mvn spring-boot:run

# 1. Listar pólizas individuales activas
curl -X GET "http://localhost:8080/polizas?tipo=INDIVIDUAL&estado=ACTIVA" \
  -H "x-api-key: 123456"

# 2. Renovar póliza (ID 1)
curl -X POST "http://localhost:8080/polizas/1/renovar" \
  -H "x-api-key: 123456"

# 3. Agregar riesgo a póliza colectiva (ID 2)
curl -X POST "http://localhost:8080/polizas/2/riesgos" \
  -H "x-api-key: 123456" \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Enfermedades graves",
    "descripcion": "Cobertura para enfermedades catastróficas",
    "montoAsegurado": 200000.0
  }'

# 4. Cancelar póliza (ID 1)
curl -X POST "http://localhost:8080/polizas/1/cancelar" \
  -H "x-api-key: 123456"

# 5. Enviar evento al mock core
curl -X POST "http://localhost:8080/core-mock/evento" \
  -H "x-api-key: 123456" \
  -H "Content-Type: application/json" \
  -d '{
    "evento": "ACTUALIZACION",
    "polizaId": 555
  }'