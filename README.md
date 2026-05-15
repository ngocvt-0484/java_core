# Practice Java Core

This project contains three Java practice exercises demonstrating core object-oriented programming concepts such as inheritance, abstraction, polymorphism, and data management.

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- A Java IDE (e.g., IntelliJ IDEA, Eclipse) or command line tools

## How to Run

1. Clone or download the project.
2. Open the project in your IDE or navigate to the project directory in the terminal.
3. Compile the Java files:
   ```
   javac -d . src/*.java src/practice3/*.java
   ```
4. Run the desired practice:
   - For Practice 1: `java Practice_1`
   - For Practice 2: `java Practice_2`
   - For Practice 3: `java practice3.Main`

## Practices Summary

### Practice 1: Shapes and Inheritance
Demonstrates basic inheritance in Java. Includes an abstract `Shape` class with `width` and `height` properties. Subclasses `Rectangle` and `Circle` override methods to calculate area and perimeter/circumference.

- **Rectangle**: Calculates area (`width * height`) and perimeter (`2 * (width + height)`).
- **Circle**: Calculates area (`π * radius²`) and circumference (`2 * π * radius`).

The main method creates instances of `Rectangle` and `Circle` and prints their information.

### Practice 2: Goods Management System
Implements a goods management system using abstraction and polymorphism. Features an abstract `HangHoa` (Goods) class with subclasses for different types of goods.

- **HangThucPham** (Food Goods): Includes production date, expiration date, and supplier. VAT is 5% of price. Evaluation: "Hard to sell" if expired and in stock.
- **HangDienMay** (Electronics): Includes warranty and power. VAT is 10% of price. Evaluation: "Selling well" if stock < 3.
- **HangSanhSu** (Ceramics): Includes manufacturer and import date. VAT is 10% of price. Evaluation: "Slow sale" if stock > 50 and stored > 10 days.

The `DSHH` class manages a list of goods, allowing addition (with duplicate code check) and listing with VAT and status.

### Practice 3: Vehicle Management System
Showcases inheritance, validation, and collection management. Includes an abstract `Vehicle` class with validation for vehicle number (5 characters), manufacturer (Honda, Yamaha, Toyota, Suzuki), and year (2001-current).

- **Owner**: Represents vehicle owners with ID (12 digits), full name, and email validation.
- **Car**: Extends `Vehicle` with seats and engine type.
- **Motorbike**: Extends `Vehicle` with engine capacity.
- **Truck**: Extends `Vehicle` with tonnage.

The `VehicleManager` class uses `ArrayList` and `HashSet` for efficient management:
- Add vehicles (checks for duplicate numbers and owner IDs).
- Search by vehicle number or owner ID.
- Delete by manufacturer.
- Sort vehicles by number descending.
- Statistics: Count of cars, motorbikes, and trucks.

The main method demonstrates adding a car and performing statistics and search operations.
