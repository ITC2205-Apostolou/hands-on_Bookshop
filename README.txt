Bookstore Management System (CLI)

This Java application supports basic bookstore sales operations for
both physical and online scenarios.

Key Features:
- Add new books to inventory
- List available books in real-time
- Sell (remove) books by title
- Type-safe design using BigDecimal and generics
- Defensive programming with clear error codes
- Consistent CLI experience with screen refresh and feedback

Core Classes:
- Book: Immutable domain object representing a book
- Inventory: Manages book storage and sales logic
- BookstoreApp: CLI controller and application entry point

Error Handling:
- E001: Invalid menu option
- E002: Invalid year of publication
- E003: Invalid numeric input
- E004: Book not found
- E005–E007: Domain validation errors

How to Run:
1. Compile: javac BookstoreApp.java
2. Run: java BookstoreApp
3. Enjoy! That's it, you've got it working ;)

Designed for clarity, extensibility, and real-world bookstore workflows.
