**Autor:** Azzeddine Lakbir Regragui
# Pricing Service - Prueba Técnica Inditex

Este microservicio proporciona una API REST para consultar el precio final (PVP) y la tarifa aplicable a un producto de una cadena específica entre fechas determinadas.

## 🏗️ Arquitectura del Proyecto
La aplicación sigue los principios de **Arquitectura Hexagonal (Puertos y Adaptadores)** para asegurar un código mantenible, testeable y desacoplado:

* **Dominio (`domain`)**: Contiene la lógica de negocio pura (Entidad `Price`) y las excepciones de dominio.
* **Aplicación (`application`)**: Define los casos de uso (`GetPriceUseCase`) y los puertos de entrada/salida.
* **Infraestructura (`infrastructure`)**: Implementa los adaptadores REST, la persistencia JPA con H2 y la configuración técnica.

---

## 🛠️ Tecnologías y Requisitos
* **Java 21**
* **Spring Boot 3.x**
* **H2 Database** (Base de datos en memoria)
* **Maven**
* **Docker** (opcional)

---

## 🚀 Ejecución del Microservicio

### Opción 1: Local (Maven)
Para arrancar la aplicación localmente, ejecuta el siguiente comando en la raíz del proyecto:
```bash 
mvn spring-boot:run
```

### Opción 2: Ejecución con Docker
#### 1 Generar el archivo JAR
```bash
mvn clean package -DskipTests
```
#### 2 Construir la imagen Docker:
```bash
docker build -t pricing-service .
```
#### 3 Arrancar el contenedor:
```bash
docker run -p 8080:8080 pricing-service
```

## Ejecución de los tests
Para ejecutar los tests. Ejecutar lo siguiente:
```bash
mvn test
```
## 📡 Detalle del API (Endpoint)
**URL:** GET /api/v1/prices


**Parámetros de entrada:** Fecha de aplicación, identificador de producto e identificador de cadena.


**Datos de salida:** Identificador de producto, identificador de cadena, tarifa a aplicar, fechas de aplicación y precio final.

---

## 📘 Documentación OpenAPI (Swagger UI)

La aplicación expone automáticamente la documentación de la API mediante **Swagger UI**, lo que permite explorar y probar los endpoints de forma interactiva.

Una vez arrancado el servicio (ya sea con Maven o Docker), puedes acceder a la documentación en:

- **Swagger UI:**  
  http://localhost:8080/swagger-ui.html

- **OpenAPI JSON:**  
  http://localhost:8080/v3/api-docs

Esto facilita la validación manual de peticiones, así como la exploración completa del contrato de la API.
