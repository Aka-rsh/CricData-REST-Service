# CricData-REST-Service 🏏
A Spring Boot REST API that manages historical ODI cricket data. Features include automated CSV parsing, player performance analysis, and a bulk-update engine for 2026 stats projection using PostgreSQL and JPA

An enterprise-grade backend service designed to handle large-scale cricket statistics.

### 🚀 Key Highlights:
- **Automated Ingestion**: Reads and cleans data from raw CSV files using a custom-built parser.
- **Smart Data Handling**: Prevents duplicate records using unique constraints and existence checks.
- **2026 Projection Engine**: A specialized service layer that updates player career spans to the year 2026 using bulk processing.
- **RESTful Architecture**: Clean API endpoints for searching, updating, and managing player profiles.

### 🛠 Tech Stack:
- **Framework**: Spring Boot 3.x
- **Persistence**: Spring Data JPA (Hibernate)
- **Database**: PostgreSQL
- **Language**: Java 17+
