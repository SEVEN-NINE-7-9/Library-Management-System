# 📚 Library Management System
**AVA Weekly Project – Week 3 | Basic → Intermediate**

A console-based Java application to manage library book records.

---

## 🚀 How to Compile & Run

### Using Terminal / Command Prompt

```bash
# 1. Navigate to the src folder
cd LibraryManagementSystem/src

# 2. Compile both Java files
javac Book.java LibraryManagementSystem.java

# 3. Run the program
java LibraryManagementSystem
```

### Using an IDE (Eclipse / IntelliJ / VS Code)
1. Open the `src/` folder as a Java project
2. Run `LibraryManagementSystem.java` as the main class

---

## 📋 Features
- ✅ Add new books (with duplicate ID check)
- ✅ Issue books (prevents re-issuing already issued books)
- ✅ Return books (validates if book was actually issued)
- ✅ View all books with status
- ✅ Pre-loaded sample books on startup
- ✅ Input validation & error handling

---

## 🏗️ Class Design

```
Book
 ├── bookId (int)
 ├── title (String)
 ├── author (String)
 ├── isIssued (boolean)
 └── display()

LibraryManagementSystem
 ├── books (ArrayList<Book>)
 ├── addBook()
 ├── issueBook()
 ├── returnBook()
 ├── viewBooks()
 ├── findBook()
 ├── bookIdExists()
 └── main()
```

---

## 💡 Concepts Covered
- Classes & Objects
- Constructors
- ArrayList
- Switch-case
- Boolean state management
- Encapsulation
- Scanner class
- Input validation

---

## 📝 Sample Menu
```
╔══════════════════════════════════╗
║   📚 Library Management System   ║
╠══════════════════════════════════╣
║  1. Add Book                     ║
║  2. Issue Book                   ║
║  3. Return Book                  ║
║  4. View All Books               ║
║  5. Exit                         ║
╚══════════════════════════════════╝
```

---

## 🔮 Possible Enhancements
- Member/User class
- Due date & fine calculation
- File handling for data persistence
- Database (JDBC) integration
- GUI using Swing / JavaFX
