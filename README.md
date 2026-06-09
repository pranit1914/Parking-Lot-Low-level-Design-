# Parking Lot Low-Level Design (LLD) in Java

## Overview

This project is a console-based Parking Lot Management System implemented in Java using Object-Oriented Programming (OOP) principles.

The system allows users to:

* Register and park different types of vehicles
* Generate parking tickets
* Calculate parking charges based on vehicle type and parking duration
* Free parking spots upon vehicle exit

The project demonstrates core LLD concepts such as Inheritance, Encapsulation, Abstraction, Polymorphism, and Composition.

---

## Features

### Vehicle Management

Supports multiple vehicle types:

* Car

  * SUV
  * Sedan
  * Hatchback

* Truck

  * Container
  * Tanker
  * Goods

* Bike

  * Superbike
  * Normal Bike

### Parking Management

* Multi-floor parking structure
* Multiple parking spots per floor
* Automatic spot allocation
* Parking spot occupancy tracking

### Ticket Management

* Generates parking tickets upon entry
* Stores:

  * Vehicle information
  * Assigned parking spot
  * Entry timestamp

### Billing System

Calculates parking fees based on:

* Vehicle type
* Vehicle category
* Parking duration

---

## Object-Oriented Design

### Abstraction

The `Vehicle` class is abstract and defines common properties and behavior for all vehicles.

```java
abstract class Vehicle {
    public abstract double getParkingRate(long hours);
}
```

---

### Inheritance

Vehicle-specific classes inherit from the `Vehicle` class.

```java
Vehicle
│
├── Car
├── Truck
└── Bike
```

---

### Polymorphism

Different vehicle types provide their own implementation of parking fee calculation.

```java
vehicle.getParkingRate(hours);
```

At runtime, the correct method is invoked based on the actual vehicle type.

---

### Encapsulation

Important fields are declared as private and can only be accessed through methods.

Example:

```java
private String vehicleNumber;
private Long phoneNumber;
```

This protects the internal state of objects.

---

### Composition

The parking structure is built using HAS-A relationships.

```text
ParkingLot
    └── ParkingFloor
            └── ParkingSpot
```

A Parking Lot contains Floors, and each Floor contains Parking Spots.

---

## Project Structure

```text
Vehicle (Abstract)
│
├── Car
├── Truck
└── Bike

ParkingLot
│
└── ParkingFloor
       │
       └── ParkingSpot

Ticket

Main
```

---

## Parking Workflow

### Entry Flow

```text
User Input
    ↓
Create Vehicle Object
    ↓
Find Available Parking Spot
    ↓
Assign Vehicle To Spot
    ↓
Generate Ticket
```

---

### Exit Flow

```text
User Presents Ticket
    ↓
Calculate Parking Duration
    ↓
Calculate Parking Charges
    ↓
Free Parking Spot
    ↓
Display Total Amount
```

---

## Sample Execution

### Vehicle Entry

```text
Enter Vehicle Type (Car/Bike/Truck):
Car

Enter Vehicle Name:
BMW

Enter Owner Name:
Samarth

Enter Vehicle Number:
MH14AB1234

Enter Phone Number:
9876543210

Enter Car Type (SUV/SEDAN/HATCHBACK):
SUV
```

Output:

```text
Vehicle Parked Successfully!
Ticket Generated at: 1754321567890
```

---

### Vehicle Exit

```text
Press ENTER when exiting vehicle...
```

Output:

```text
Payment Done!
Total Amount: 200
```

---

## Design Decisions

### Why Abstract Vehicle?

All vehicle types share common information:

* Vehicle Name
* Owner
* Vehicle Number
* Phone Number

The abstract class avoids code duplication and improves maintainability.

---

### Why Enums?

Enums provide type safety and prevent invalid values.

Example:

```java
enum CarType {
    SUV,
    SEDAN,
    HATCHBACK
}
```

---

### Why Composition?

A Parking Lot is made of Floors and Floors are made of Spots.

This represents a HAS-A relationship and is more appropriate than inheritance.

---

## Future Enhancements

Possible improvements:

* Multiple floors
* Entry and Exit Gates
* Parking Spot Types

  * Compact
  * Large
  * Electric Vehicle Spots
* Payment Gateway Integration
* Database Support
* Thread-safe Parking Allocation
* Parking Allocation Strategies

  * Nearest Spot
  * VIP Spot
  * Reserved Spot
* Admin Dashboard
* REST APIs using Spring Boot

---

## Technologies Used

* Java
* OOP Concepts
* Collections Framework
* ArrayList
* Scanner

---

## Learning Outcomes

Through this project, the following concepts were implemented and practiced:

* Low-Level System Design (LLD)
* Object-Oriented Programming (OOP)
* Inheritance
* Encapsulation
* Abstraction
* Polymorphism
* Composition
* Collections Framework
* Runtime Object Creation
* Parking Lot Design Patterns

---

## Author

Pranit Pawar.

