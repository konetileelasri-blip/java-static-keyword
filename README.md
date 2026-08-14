# Java Static Keyword

A simple Java program demonstrating how the `static` keyword is used in Java.

## 📌 Topics Covered

* `static` keyword
* Static variables
* Instance variables
* Constructors
* Static data shared between objects

## 📂 Project Structure

```text
java-static-keyword/
│
├── StaticKeyword.java
└── README.md
```

## 💻 Program

The `StaticKeyword.java` program demonstrates a static variable that is shared by multiple objects of the same class.

## 🔹 What is the `static` Keyword?

The `static` keyword is used to create members that belong to the **class** rather than individual objects.

A static variable has only one shared copy for the class.

## 🔹 Static Variable

```java
static String college = "ABC College";
```

The `college` variable is shared by all `Student` objects.

Both `student1` and `student2` use the same `college` value.

## 🔹 Instance Variables

Instance variables belong to individual objects.

```java
String name;
int age;
```

For example:

```text
student1 → John, 20
student2 → Alice, 22
```

Each object has its own `name` and `age`.

## 📊 Static vs Instance

| Type     | Belongs To | Example       |
| -------- | ---------- | ------------- |
| `static` | Class      | `college`     |
| Instance | Object     | `name`, `age` |

## ▶️ How to Run

### Compile

```bash
javac StaticKeyword.java
```

### Run

```bash
java StaticKeyword
```

## 🖥️ Sample Output

```text
Name: John
Age: 20
College: ABC College

Name: Alice
Age: 22
College: ABC College
```

## 🎯 Purpose

This project is designed for Java beginners to understand the difference between static and instance members and how the `static` keyword works.

## 👨‍💻 Author

K.Leelasri

## 📄 License

This project is for educational purposes.
# java-static-keyword
