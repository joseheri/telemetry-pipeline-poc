Self-Healing Telemetry Pipeline (Proof of Concept)
📌 Project Overview
This project demonstrates a fault-tolerant, distributed data ingestion pipeline designed for mission-critical telemetry (e.g., aircraft flight data). It focuses on System Reliability and Automated Remediation, ensuring zero data loss even when valid and invalid data streams are intermixed at high velocity.

Core Objective: Implement "At-Least-Once" processing semantics with a "Dead Letter Queue" (DLQ) pattern to handle data consistency failures without interrupting the main ingestion pipe.

Architecture
The system follows an Event-Driven Architecture using Apache Kafka for decoupling and buffering.

The Data Flow
Telemetry Producer (The "Jet"): Simulates a high-velocity edge node sending JSON flight data.

Simulation: Randomly injects "Poison Pill" messages (invalid timestamps) to simulate sensor corruption.

Ingestion Consumer (The "Gatekeeper"): Reads the stream in real-time.

Logic: Validates schema conformity.

Happy Path: Valid data is processed (simulated persistence).

Failure Path: Invalid data is caught and routed to a Dead Letter Queue (DLQ). The consumer never crashes.

Remediation Service (The "Control Plane"): A dedicated microservice listening only to the DLQ.

Logic: Identifies known error patterns (e.g., Date Format Mismatches), applies a fix, and replays the corrected data back to the main stream.

🛠 Tech Stack
Language: Java 21 (LTS)

Framework: Spring Boot 3.5.9

Messaging: Apache Kafka (running via Docker)

Containerization: Docker Compose (Kafka + Zookeeper)

Build Tool: Maven
