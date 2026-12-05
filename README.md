# Smart Support Ticket System (Java + MySQL)

Layered Back-end application built in **Java 17** and **MySQL** for enterprise support ticket management, featuring an automated rule-based priority engine and SQL injection prevention via `PreparedStatement`.

## 🏗️ Architecture & Layers
- `model/` — Data entities (`Ticket.java`).
- `config/` — JDBC database connection manager (`DatabaseConnection.java`).
- `dao/` — Full CRUD operations and priority filtering using `PreparedStatement` (`TicketDAO.java`).
- `service/` — Automated business logic for ticket classification (`CRITICA`, `ALTA`, `MEDIA`) (`TicketService.java`).
- `Main.java` — Interactive CLI console interface.

## 📋 Business Rules (`RULES.md`)
The system automatically evaluates incoming ticket subjects and descriptions to assign urgency levels before persisting records into MySQL (`schema.sql`).

## 🛠️ Tech Stack
* **Language:** Java 17 (JDK)
* **Database:** MySQL 8.0+ (JDBC)
* **Workflow:** Spec-driven development (`RULES.md` Source of Truth) with GitHub Copilot Agent
