
# Pesapal Junior Dev Challenge 2026 – Mini RDBMS (Java)

## Overview
This project is a **from-scratch implementation of a simple relational database engine** written in Java.
It supports:
- Table creation with column types
- Primary key enforcement
- CRUD operations
- Basic SELECT queries
- Simple JOIN (nested loop)
- Interactive SQL-like REPL
- Demonstration web app readiness

This project is intentionally simple and heavily documented to demonstrate
**clear thinking, determination, and understanding of core database concepts**.

## Features
- SQL-like syntax
- In-memory storage engine
- HashMap-based indexing
- Console REPL
- Extendable design

## Run
```bash
java -cp . com.pesapal.minirdb.Main
```

## Example
```sql
CREATE TABLE users (id INT PRIMARY KEY, name TEXT);
INSERT INTO users VALUES (1, 'Moses');
SELECT * FROM users;
```

## Limitations
- No persistence (in-memory only)
- Minimal SQL grammar
- No query optimizer

## Author
Moses Macharia
