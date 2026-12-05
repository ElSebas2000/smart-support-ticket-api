# Source of Truth: Smart Support Ticket System (Java + MySQL)

## 1. Objetivo del Sistema
Sistema Back-end en Java para la gestión de tickets de soporte técnico empresarial con asignación automática de prioridad basada en reglas de negocio y persistencia en MySQL.

## 2. Arquitectura y Restricciones Técnicas
- **Lenguaje:** Java (JDK 17+).
- **Base de Datos:** MySQL 8.0+ usando JDBC (`java.sql.*`) con `PreparedStatement` obligatorio para prevenir inyección SQL.
- **Patrón de Diseño:** Separación estricta por capas:
  1. `model/` (Entidades: `Ticket.java`)
  2. `config/` (Conexión a MySQL: `DatabaseConnection.java`)
  3. `dao/` (Acceso a datos CRUD: `TicketDAO.java`)
  4. `service/` (Reglas de negocio: `TicketService.java`)
  5. `Main.java` (Punto de entrada y pruebas de consola)

## 3. Reglas de Negocio Inmutables (Priorización Automática)
Al crear un nuevo ticket, el sistema evalúa el texto del `asunto` y `descripcion` (en minúsculas):
- **CRITICA:** Si contiene palabras clave como `"caida"`, `"servidor"`, `"pago"`, `"hackeo"`, `"error 500"`.
- **ALTA:** Si contiene palabras clave como `"lento"`, `"factura"`, `"acceso"`, `"contraseña"`.
- **MEDIA:** Cualquier otra solicitud estándar.

## 4. Estados Válidos del Ticket
- `ABIERTO` (Estado inicial por defecto)
- `EN_PROCESO`
- `RESUELTO`
