🔐 Vigenere Cipher Java GUI Project

This project is a Java GUI application that demonstrates the Vigenere Cipher Encryption Algorithm as part of the BYM468 – Cryptography Course (2025–2026 Academic Year).
It allows users to encrypt, decrypt, and analyze key lengths of cipher texts through an interactive and simple graphical interface.

🧩 Features
1. Encryption

Users can input plain text and a key.

The app will generate and display the cipher text.

Supports the Turkish alphabet (A–Z, no punctuation or spaces).

Non-alphabetic characters are automatically ignored.

2. Decryption

Users can input cipher text and the key.

The app will output the original plain text.

3. Key Length Analysis

Users can input a cipher text and a maximum key length.

The program tests key lengths from 1 to max.

It calculates letter coincidence counts (same letters at same positions when shifted).

Displays results as a list and highlights the most probable key length.

🧠 How It Works

Implements the Vigenere Cipher formula:

E(x) = (P(x) + K(x)) mod 29
D(x) = (C(x) - K(x) + 29) mod 29


where 29 corresponds to the size of the Turkish alphabet.

Spaces and punctuation marks are removed automatically before processing.

All logic is implemented with Object-Oriented Programming (OOP) structure:

VigenereCipher.java → Core encryption/decryption logic

KeyLengthAnalyzer.java → Key length probability calculations

MainFrame.java → GUI logic and event handling

Main.java → Application entry point

🖥️ Technologies Used

Java (JDK 17+)

Swing GUI Framework

Object-Oriented Programming (OOP)

NetBeans / IntelliJ IDEA Compatible

🚀 How to Run

Clone the repository:

git clone https://github.com/yourusername/VigenereCipher-JavaGUI.git


Open in your IDE (NetBeans, IntelliJ, or VSCode).

Compile and run Main.java.

Start encrypting, decrypting, or analyzing key lengths instantly!

📂 Project Structure
VigenereCipher-JavaGUI/
│
├── src/
│   ├── main/
│   │   ├── Main.java
│   │   ├── gui/
│   │   │   └── MainFrame.java
│   │   ├── logic/
│   │   │   ├── VigenereCipher.java
│   │   │   └── KeyLengthAnalyzer.java
│
├── README.md
└── LICENSE

🧑‍💻 Author

Haluk Alireisoğlu
Istanbul Health and Technology University
BYM468 Course Project

📜 License

This project is open-source and licensed under the MIT License.
