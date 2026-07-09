# 🎂 Age Calculator in Java

A simple **Java console application** that calculates a person's age based on their **date of birth** using Java's modern **Time API** (`LocalDate` and `Period`).

---

## ✨ Features

- 📅 Accepts date of birth in `YYYY-MM-DD` format
- ⏰ Automatically uses the current system date
- 🎯 Calculates age accurately in years
- 💻 Simple and beginner-friendly console application
- 🚀 Uses Java's `java.time` package

---

## 🛠 Requirements

- ☕ Java 8 or later

---

## 📂 Project Structure

```text
Age-Calculator/
│── 📄 main.java
│── 📘 README.md
```

---

## ▶️ How to Run

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/your-username/age-calculator-java.git
cd age-calculator-java
```

### 2️⃣ Compile the Program

```bash
javac main.java
```

### 3️⃣ Run the Program

```bash
java main
```

---

## 💡 Example

### 📝 Input

```text
Enter Date of birth (YYYY-MM-DD): 2002-05-18
```

### 📤 Output

```text
You Age is: 24
```

> **Note:** The output depends on your current system date.

---

## 📌 How It Works

1. 📥 Reads the user's date of birth.
2. 📅 Converts the input into a `LocalDate`.
3. ⏳ Gets the current date using `LocalDate.now()`.
4. 🧮 Calculates the difference using `Period.between()`.
5. 🎉 Displays the age in years.

---

## 💻 Technologies Used

- ☕ Java
- 📅 `java.time.LocalDate`
- ⏳ `java.time.Period`
- ⌨️ `Scanner`

---

## 🚀 Future Improvements

- ✅ Display **years, months, and days**
- 🛡 Add input validation
- ⚠️ Handle invalid date formats
- 🖥 Create a GUI version
- 📦 Build with Maven or Gradle

---

## 📄 License

This project is licensed under the **MIT License**.

---

### ⭐ If you found this project helpful, consider giving it a star on GitHub!
