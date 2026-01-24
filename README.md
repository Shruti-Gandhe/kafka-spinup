📦 Kafka Producer–Consumer with Spring Boot & Docker:

- A simple Apache Kafka producer–consumer application built using Spring Boot, demonstrating asynchronous message communication with Kafka running inside Docker.
- This project is designed as a learning + internship-level project to understand real-world event-driven systems.
-----------------------------------------------------------------------------------------------------------------------------------------------------------------------

🚀 Features:

- Spring Boot REST API
- Kafka Producer sends order events
- Kafka Consumer listens and processes orders
- JSON serialization/deserialization
- Kafka & Zookeeper managed via Docker Compose
- Clean project structure with proper configuration

-----------------------------------------------------------------------------------------------------------------------------------------------------------------------

🛠️ Tech Stack:

- Java 17
- Spring Boot 3
- Apache Kafka
- Docker & Docker Compose
- Maven

-----------------------------------------------------------------------------------------------------------------------------------------------------------------------

📁 Project Structure:

kafka-spinup/
 │
 ├── docker-compose.yml
 ├── pom.xml
 ├── README.md
 │
 └── src/main/java/com/example/kafkaspinup
     ├── KafkaSpinupApplication.java
     ├── controller
     │    └── OrderController.java
     ├── kafka
     │    ├── OrderProducer.java
     │    └── OrderConsumer.java
     ├── model
     │    └── Order.java
     └── config
          └── KafkaConfig.java

-----------------------------------------------------------------------------------------------------------------------------------------------------------------------

⚙️ Prerequisites

Make sure you have installed:
- Java 17+
- Maven
- Docker & Docker Compose
- Git

-----------------------------------------------------------------------------------------------------------------------------------------------------------------------

▶️ How to Run the Project

1️⃣ Start Kafka & Zookeeper:

docker compose up -d


- Check containers:

docker ps

2️⃣ Run Spring Boot Application:

./mvnw spring-boot:run


 App runs on:

http://localhost:8080

-----------------------------------------------------------------------------------------------------------------------------------------------------------------------

📬 API Usage
➤ Send Order to Kafka

POST /orders:

curl -X POST http://localhost:8080/orders \
-H "Content-Type: application/json" \
-d '{
  "user": "Maya",
  "item": "Pizza",
  "quantity": 2
}'

----------------------------------------------------------------------------------

📥 Kafka Consumer Output
📦 Received order: 2 x Pizza from Maya

----------------------------------------------------------------------------------

🧠 What This Project Demonstrates

- Event-driven architecture
- Kafka producer-consumer workflow
- Spring Kafka configuration
- Dockerized Kafka setup
- Clean backend design

----------------------------------------------------------------------------------

🔮 Future Enhancements

- Persist orders in a database
- Add retry & error handling
- Multiple Kafka partitions
- Consumer groups scaling
- Integration with frontend / microservices
----------------------------------------------------------------------------------
