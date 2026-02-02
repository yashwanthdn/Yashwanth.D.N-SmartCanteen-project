# Yashwanth.D.N-SmartCanteen-project
1. Introduction

The Smart Canteen Pre-Order System is a menu-driven, command-line application developed using Core Java, MySQL, and JDBC.
The system allows customers to pre-order food items, reducing waiting time and improving canteen efficiency.
Canteen staff can manage food items and view customer orders.

2. Objectives of the Project

* To develop a real-world canteen pre-order system
* To understand Java–MySQL connectivity using JDBC
* To implement CRUD operations
* To apply menu-driven programming concepts
* To improve database design and query skills


3. Scope of the Project

* Customer registration and login
* Viewing available food items
* Placing food orders
* Viewing order history
* Staff management of food items
* Viewing all customer orders
* The project is designed for learning purposes and can be extended with advanced features.


4. Technology Stack
* Technology	Description
* Programming Language	Core Java
* Database	MySQL
* Connectivity	JDBC
* Interface	Command Line (CLI)
* IDE	Eclipse / IntelliJ / VS Code
* OS	Windows / Linux / macOS



5. System Requirements
Hardware Requirements

* Minimum 4 GB RAM
* Standard processor
* 10 GB free disk space
* Software Requirements
* JDK 8 or higher
* MySQL Server
* MySQL Connector/J (JDBC Driver)
* Java IDE or Command Prompt




6. Project Architecture

The project follows a DAO (Data Access Object) architecture.

Components:

* Main Class – Handles user interface and menu navigation
* DAO Classes – Perform database operations
* DBConnection Class – Manages JDBC connection

7. Modules Description
7.1 Customer Module

* Customer registration
* Customer login
* View food menu
* Place food order
* View order history

7.2 Staff Module

* Staff login
* Add food items
* Update food prices
* Delete food items
* View all customer orders

8. Class Description
8.1 DBConnection.java

* Establishes connection between Java application and MySQL database
* Uses JDBC DriverManager

8.2 UserDAO.java

* Handles customer registration and login
* Performs authentication operations

8.3 StaffDAO.java

Authenticates staff users

8.4 FoodDAO.java

* Adds, updates, deletes food items
* Displays available food menu

8.5 OrderDAO.java

* Places food orders
* Displays customer orders and all orders

8.6 Main.java

* Entry point of the application
* Controls application flow using menus

9. Application Workflow

* User starts the application
* User chooses role (Customer / Staff)
* Customer can register or login
* Customer places food orders
* Staff manages food items
* Orders are stored in the database
* User logs out or exits

10. Sample Output



=== SMART CANTEEN SYSTEM ===
1. Customer Login
2. Customer Registration
3. Staff Login
4. Exit

--- CUSTOMER MENU ---
1. View Menu
2. Place Order
3. View My Orders
4. Logout

--- STAFF MENU ---
1. Add Food
2. Update Price
3. Delete Food
4. View All Orders
5. Logout




11. Advantages of the System

* Reduces waiting time in canteen
* Easy to use and understand
* Efficient order management
* Real-world use case
* Simple and scalable design



12. Limitations

* Passwords are not encrypted
* Command-line interface only
* No online payment system
* No order cancellation feature



13. Future Enhancements

* Password encryption & security
* Order cancellation & modification
* Daily menu scheduling
* Payment gateway integration
* GUI using JavaFX or Swing
* Mobile or web application version

14. Conclusion

The Smart Canteen Pre-Order System successfully demonstrates the integration of Core Java, MySQL, and JDBC to create a practical, menu-driven application.
The project enhances understanding of database connectivity, SQL queries, and object-oriented programming concepts.

15. References

* Java Official Documentation
* MySQL Documentation
* JDBC API Reference
