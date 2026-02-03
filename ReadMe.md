# 🕒 Distributed Job Scheduler (Spring Boot)

A **distributed, fault-tolerant job scheduling system** built using **Java and Spring Boot**, supporting **recurring jobs, DAG-based dependencies, retries, and at-least-once execution semantics**.

This project focuses on **system design, correctness, and scalability**, rather than being a simple cron wrapper.

---

## ✨ Features

- ✅ Distributed scheduling with **multiple scheduler instances**
- 🔁 Support for **recurring (cron-based) jobs**
- 🔗 **DAG-based job dependencies** (jobs run only after all parents succeed)
- ♻️ **Retry mechanism** with safe re-execution
- ⚖️ **At-least-once execution semantics**
- 🔒 **Concurrency-safe job claiming** using optimistic locking
- 🧠 Clear separation of **job definition, dependencies, and execution instances**
- 🧩 Pluggable execution model (HTTP / Java – extensible)

---

## 🏗️ High-Level Architecture
Client
↓
Job API Service
↓
Relational Database (Metadata + State)
↓
Schedulers (multiple instances)
↓
Task Queue
↓
Workers (multiple instances)


### Design Principles
- **Schedulers decide _what_ should run**
- **Workers decide _how_ it runs**
- Database is the **source of truth**
- Queue is used only for **decoupling**, not correctness

---

## 🧩 Core Concepts

### 1. Job Definition
Represents the **intent** of a job:
- Execution type (HTTP / Java)
- Schedule (cron)
- Retry policy
- Parent failure behavior

Job definitions are **static and immutable**.

---

### 2. Job Dependency (DAG)
Defines **execution order constraints**:
- Directed Acyclic Graph (DAG)
- Validated at creation time
- Used to determine job readiness

---

### 3. Job Instance
Represents **one execution attempt**:
- Tracks state, retries, and ownership
- Handles concurrency and failures
- Multiple instances can exist for the same job definition

---

## 🔄 Job Lifecycle (State Machine)

PENDING
↓
CLAIMED
↓
RUNNING
↓
SUCCESS
or
FAILED → (retry) → PENDING



- Only `PENDING` jobs are eligible for scheduling
- `CLAIMED` ensures a job is owned by only one scheduler
- Timeouts are used to recover stuck jobs

---

## 🔐 Concurrency Model

- Uses **optimistic locking** with versioning
- Atomic `UPDATE` queries for job claiming
- No `SELECT FOR UPDATE`
- No leader election

This design:
- Avoids deadlocks
- Scales horizontally
- Matches real-world schedulers (e.g., Airflow, Kubernetes controllers)

---

## ⚠️ Failure Handling

| Failure Scenario | Handling Strategy |
|-----------------|------------------|
| Scheduler crash | Job recovered via claim timeout |
| Worker crash | Job retried |
| Duplicate execution | Accepted by design |
| Queue message loss | Job re-queued via timeout recovery |

> The system prioritizes **availability and recovery** over strict exactly-once guarantees.

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot 3
- Spring Data JPA
- PostgreSQL / MySQL
- In-memory task queue (v1, replaceable)

---

## 🚀 Running the Project

### Start the application
```bash
mvn spring-boot:run



