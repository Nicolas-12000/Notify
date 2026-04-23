# Sistema de Notificaciones Universidad 🎓

Este proyecto es una implementación de un sistema de notificaciones para una universidad, desarrollado como parte de una tarea de **Programación Orientada a Objetos (POO)**. El objetivo es demostrar la aplicación de principios sólidos de diseño y patrones de arquitectura en Java con Spring Boot.

## 🚀 Propósito del Proyecto
El sistema permite gestionar y enviar diferentes tipos de notificaciones (Calificaciones, Matrícula, Cancelación de Clases, Eventos) a través de múltiples canales (Email, SMS, Notificaciones Móviles).

### Principios de POO Aplicados:
- **Abstracción**: Uso de clases abstractas para definir el comportamiento común de las notificaciones.
- **Herencia (JOINED)**: Implementación de una jerarquía de clases para especializar los canales de notificación, utilizando una estrategia de base de datos normalizada.
- **Polimorfismo**: Uso del patrón **Strategy** para el envío de mensajes, donde cada canal tiene su propia lógica de ejecución.
- **Encapsulamiento**: Protección de datos mediante modificadores de acceso y uso de DTOs para la comunicación con la API.
- **Principios SOLID**:
    - *S (Responsabilidad Única)*: Cada clase tiene una tarea clara.
    - *O (Abierto/Cerrado)*: Fácil de extender para nuevos canales (ej. WhatsApp) sin modificar el núcleo.
    - *D (Inversión de Dependencias)*: El servicio depende de interfaces, no de implementaciones concretas.

## 🛠️ Tecnologías Utilizadas
- **Java 21**
- **Spring Boot 3.4.5**
- **Spring Data JPA**
- **PostgreSQL** (Base de Datos)
- **Lombok** (Productividad)
- **Postman** (Pruebas de API)

## 📋 Requisitos Previos
- Tener instalado **Java 21**.
- Tener una base de datos **PostgreSQL** llamada `notify_db`.
- (Opcional) Ajustar credenciales en `src/main/resources/application.properties`.

## ⚙️ Cómo Ejecutar
1. Clonar o descargar el proyecto.
2. Abrir una terminal en la raíz del proyecto.
3. Ejecutar el comando:
   ```bash
   ./mvnw spring-boot:run
   ```

## 🧪 Pruebas con Postman
Para facilitar la calificación y pruebas, se ha incluido el archivo `postman_collection.json`.
1. Abre Postman.
2. Haz clic en **Import**.
3. Selecciona el archivo `postman_collection.json` de la carpeta raíz.
4. Ejecuta las peticiones configuradas para probar los endpoints de Email, SMS y Móvil.

---
*Desarrollado para la asignatura de Programación Orientada a Objetos.*
