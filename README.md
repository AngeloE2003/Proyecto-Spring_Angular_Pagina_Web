
# 🍰 Dulce Alegría - Backend

Backend del sistema E-Commerce y gestión para la pastelería "Dulce Alegría". Desarrollado como una **API RESTful** utilizando **Spring Boot 3** y **Java**. Implementa una arquitectura profesional de N-Capas, asegurando un diseño escalable, seguro y fácil de mantener para comunicarse con un Frontend en Angular.

## 🚀 Características Principales
* **Arquitectura N-Capas:** Separación limpia de responsabilidades (Controllers, Services, Repositories, Entities y DTOs).
* **Seguridad Avanzada (JWT):** Autenticación *Stateless* usando JSON Web Tokens y Spring Security. Rutas protegidas con control de acceso basado en roles (`USER` y `ADMIN`) para resguardar el Dashboard.
* **Patrón DTO (Data Transfer Object):** Uso de cajas de transporte (ej. `DashboardKpiDTO`, `PedidoRecienteDTO`) para agrupar y enviar datos ligeros y seguros al frontend sin exponer la estructura interna de la base de datos.
* **Transaccionalidad (`@Transactional`):** Protección de operaciones críticas del negocio (como el registro simultáneo de la boleta de compra y el carrito en las tablas `pedidos` y `detalle_pedidos`).
* **Cálculos Optimizados:** Consultas SQL nativas y JPQL (`SUM`, `COUNT`) delegadas directamente a la base de datos MySQL para optimizar el rendimiento del panel de control.
* **CORS Global:** Configuración centralizada de *Cross-Origin Resource Sharing* para autorizar la conexión segura con el cliente local en el puerto 4200.

## 🛠️ Tecnologías y Dependencias
* **Framework Core:** Java 17+, Spring Boot 3 (Spring Web).
* **Persistencia de Datos:** Spring Data JPA, Hibernate, MySQL Connector/J.
* **Seguridad:** Spring Security, JJWT (API, Impl y Jackson v0.12.5).
* **Utilidades:** Lombok (para reducción de código repetitivo *boilerplate*), Validation I/O y Spring Boot DevTools.

## 📂 Estructura del Proyecto
El código base reside en `src/main/java/com/grupo06/backend_dulce_alegria/` organizado en:
* `/controller`: Expone los endpoints de la API (ej. `ProductoController`, `DashboardController`).
* `/model/entity`: Clases espejo de las tablas de MySQL (ej. `Producto`, `Cliente`).
* `/model/repository`: Interfaces `JpaRepository` con consultas personalizadas `@Query`.
* `/model/service`: Lógica principal del negocio.
* `/model/DTO`: Objetos de transferencia de información diseñados a la medida de la vista.
* `/security`: Configuración de filtros HTTP, generación/verificación de tokens (`JwtUtil`) y configuración de rutas (`SecurityConfig`).

## ⚙️ Requisitos Previos
* **Java Development Kit (JDK)** 17 o superior.
* **Apache Maven**.
* **MySQL Server** (versión 8.0+ recomendada).

## 💻 Configuración y Ejecución Local

1. **Configurar la Base de Datos:**
   Abre MySQL Workbench y ejecuta el *Seed Script* SQL del proyecto para generar el esquema `reposteria_dulce_alegria` junto con todas sus tablas y datos ficticios poblados.

2. **Configurar Credenciales:**
   Navega al archivo `src/main/resources/application.properties` y ajusta las credenciales para que coincidan con tu usuario local de MySQL:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/reposteria_dulce_alegria?serverTimezone=America/Lima
   spring.datasource.username=root
   spring.datasource.password=TU_CONTRASEÑA_AQUI
   spring.jpa.hibernate.ddl-auto=update
   ```

3. **Instalar dependencias y arrancar el servidor:**
   Desde la terminal en la raíz del proyecto, ejecuta el siguiente comando mediante Maven Wrapper:
   ```bash
   ./mvnw spring-boot:run
   ```

4. **Verificación:**
   El servidor backend local se levantará de forma predeterminada en el puerto `8080`. Puedes probar el acceso a una API pública abriendo en tu navegador:
   [http://localhost:8080/api/productos](http://localhost:8080/api/productos)

---
**Nota:** Este repositorio contiene únicamente la lógica del servidor y la base de datos (Backend). La interfaz de usuario dinámica se encuentra en un repositorio separado (Frontend en Angular).
