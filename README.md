🧠 Fault-Tolerant Event Processing System

This project implements a fault-tolerant data ingestion and processing system designed to safely handle unreliable client data, prevent duplicate processing, and expose consistent aggregated outputs.

🚀 Features

Handles unreliable and schema-less client events

Normalizes incoming data into a canonical format

Prevents double processing using fingerprint-based idempotency

Safely handles partial failures and retries

Stores raw events to avoid data loss

Exposes aggregation API with filtering support

Clean layered architecture using Spring Boot

🏗 Architecture Overview
Client → Ingestion API → Normalization Layer → Deduplication Layer → Storage → Aggregation API


Project structure:

controller   → REST APIs
service      → Business logic
repository   → Database access
model        → Domain entities
dto          → API responses
util         → Normalization, fingerprinting, parsing

🧪 Example Input
{
  "source": "client_A",
  "payload": {
    "metric": "sales",
    "amount": "1200",
    "timestamp": "2024/01/01"
  }
}


Normalized format:

{
  "client_id": "client_A",
  "metric": "sales",
  "amount": 1200,
  "timestamp": "2024-01-01T00:00:00Z"
}

🛡 How the System Prevents Double Counting

Each normalized event generates a deterministic fingerprint from its key fields.
Before inserting into the database, the system checks for an existing fingerprint.
If found, the event is ignored — ensuring idempotent processing even across retries.

💥 What Happens If the Database Fails Mid-Request

Raw events are always persisted first.
If any failure occurs after that point:

Raw data remains stored

Normalized processing is safely retried

Deduplication prevents duplicate inserts

System remains in a consistent state

📊 Aggregation API

Supports aggregated queries such as:

GET /api/aggregate?client=client_A&from=2024-01-01T00:00:00Z&to=2030-01-01T00:00:00Z


Returns totals and counts for reporting.

⚠ What Would Break First at Scale

Database write throughput

Aggregation query performance

Memory usage for very large payloads

These can be improved using batching, indexing, caching, and async processing.

🧑‍💻 Tech Stack

Java 17

Spring Boot

Spring Data JPA

H2 / SQL database

Maven
