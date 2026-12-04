# MedLogix - Client Contract & Delay Penalty Portal

## Overview

MedLogix is a healthcare logistics management application developed as part of the MindMatrix Industry Simulation Project (Track A).

It automates delivery tracking, SLA-based penalty calculations and vendor payout reporting to reduce manual calculations and billing disputes.

## Technology Stack

- Java
- Spring Boot
- MySQL

Frontend: HTML, CSS and JavaScript.

## Features

- Record scheduled and actual delivery details.
- Automatically identify delayed deliveries.
- Apply a flat 5% penalty for SLA violations.
- Generate vendor-wise payout summaries.
- Maintain persistent delivery history and audit records.
- Handle duplicate delivery IDs, missing timestamps and negative payouts.
- Interactive operations dashboard.

## Business Logic

- On-time delivery: No penalty.
- Delayed delivery: 5% deduction from the original payout.
- Net Payout = Original Payout - Penalty Amount.

## Project Structure

```
MedLogix/
├── src/main/java/com/medlogix/medlogix/
│   ├── controller/
│   ├── service/
│   ├── repository/
│   ├── entity/
│   ├── dto/
│   ├── enums/
│   └── exception/
├── src/main/resources/
│   ├── static/
│   │   ├── index.html
│   │   ├── style.css
│   │   └── script.js
│   └── application.properties
├── pom.xml
├── README.md
└── TECH_CHOICES.md
```

## REST APIs

- POST `/api/deliveries` - Record delivery and calculate penalty.
- GET `/api/deliveries` - Retrieve delivery history.
- GET `/api/reports/vendors` - Get vendor-wise payout summary.

## Architecture

The application follows a layered monolithic architecture.

Controller -> Service -> Repository -> MySQL

## How to Run

1. Clone the repository.
2. Create a MySQL database named `medlogix_db`.
3. Configure `DB_USERNAME` and `DB_PASSWORD` environment variables.
4. Run `MedlogixApplication.java`.
5. Open http://localhost:8080/ in your browser.

## Future Enhancements

- Separate vendor and contract management.
- Configurable penalty rates.
- Bulk CSV ingestion.
- Authentication and authorization.
