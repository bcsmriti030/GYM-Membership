# GYM Membership Management System

## Description
This is a Java-based GUI application for managing gym memberships. Users can add Regular and Premium members, manage their details, track attendance, and handle payments. The project applies Object-Oriented Programming (OOP) concepts.

## Features
- Add **Regular Member** and **Premium Member** (inheritance-based classes)
- Activate/deactivate memberships
- Mark attendance and track loyalty points
- Upgrade regular member's plan (Basic → Standard → Deluxe)
- Pay due amount for premium members and calculate discount on full payment
- Save member details to file and read from file
- Display and clear member details
- Simple GUI built using Java Swing

## Technologies Used
- **Language:** Java
- **GUI Framework:** Java Swing (JFrame, JButton, JTextField, JComboBox, JRadioButton)
- **IDE:** BlueJ
- **File Handling:** Java I/O (BufferedReader, FileWriter) — member details stored in a `.txt` file

## Project Structure
- `GymMember.java` – Abstract parent class (common attributes/methods)
- `RegularMember.java` – Subclass for regular members (plan, price, upgrade logic)
- `PremiumMember.java` – Subclass for premium members (personal trainer, payment, discount logic)
- `GymGUI.java` – Main GUI class handling the interface and functionality

## How to Run
1. Clone or download this repository
2. Open the project in BlueJ (using the `package.bluej` file)
3. Compile `GymGUI.java`
4. Create an object of the `GymGUI` class (right-click → "new GymGUI()")
5. The application window will open, allowing you to add/manage members

## Membership Plans
| Membership Type | Plan     | Price (NPR) |
|-----------------|----------|-------------|
| Regular         | Basic    | 6,500       |
| Regular         | Standard | 12,500      |
| Regular         | Deluxe   | 18,500      |
| Premium         | -        | 50,000      |

## Author
Smriti C  
Student at Islington College

## License
This project is for educational purposes only.
