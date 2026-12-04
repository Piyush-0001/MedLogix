# Technology Choices - MedLogix

## Why Java?

I selected Java because it is my primary programming language,
which allowed me to develop the application efficiently within
the limited project timeline.

Java's static typing helps identify type-related errors at
compile time. BigDecimal provides precise financial calculations,
while LocalDateTime supports delivery timestamp comparisons.

Although other languages can provide similar functionality,
Java was the most practical choice considering my existing
skills and the project requirements.

## Why Spring Boot?

I selected Spring Boot over traditional Servlet and JDBC-based
development because it reduces manual configuration and
repetitive code.

Spring Data JPA, dependency injection and built-in REST API
support allowed me to focus more on delivery processing,
penalty calculation and vendor reporting.

## Why MySQL?

The application handles structured delivery records and financial
information that must remain available after application restarts.

MySQL provides primary key constraints for duplicate prevention,
DECIMAL storage for monetary accuracy, transaction support and
SQL aggregation for vendor-wise payout reports.

These features directly address the application's data integrity
and reporting requirements.

## Alternative Considered

I considered CSV-based storage because it is lightweight and
requires minimal setup.

However, duplicate prevention, concurrent access and vendor-wise
reporting would require additional manual implementation.
MySQL provides these capabilities with less application-level
complexity.

## What Happens If Daily Data Grows 10x?

The current delivery history API retrieves all records at once.
With significant data growth, this could increase memory usage,
API response time and browser rendering time.

Vendor-wise report generation may also become slower.

To address these bottlenecks, I would introduce:

- Pagination for delivery history.
- Indexing based on frequently executed queries.
- Batch processing for bulk data ingestion.

I would measure application performance before introducing
further architectural changes.

## Architecture Decision

I selected a layered monolithic architecture because the
application has a limited business scope.

Separating controllers, services and repositories improves
maintainability without introducing the deployment and
networking complexity of microservices.
