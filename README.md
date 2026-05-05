# Inventory Tracking System

##  Overview
Java + Oracle XE project demonstrating CRUD operations with JDBC.  
Built in NetBeans IDE, structured into packages for CV and exam readiness.

## Requirements
- Oracle XE 11g
- NetBeans IDE
- ojdbc6.jar driver

##  Setup
1. Create `inventory` user in Oracle XE.
2. Add `ojdbc6.jar` to NetBeans project Libraries.
3. Update `DatabaseConnection.java` with your credentials.

##  Usage
Run `Main.java` to test CRUD:
- Add items
- List items
- Update items
- Delete items
##  Database Setup
SQL script is provided in `/sql/items_table.sql`:
- Creates `items` table
- Creates `items_seq` sequence
- Creates `items_trigger` for auto‑increment IDs
