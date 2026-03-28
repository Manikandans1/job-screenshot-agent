# 🚀 Job Screenshot Agent

## 📌 Overview

The Job Screenshot Agent is a production-level automation system built using Java Spring Boot.

This application reads job URLs from an Excel file, opens each URL using Selenium WebDriver, captures screenshots, and sends an email with results. The system is designed to handle failures gracefully and continue execution even if some URLs fail.

---

## ⚙️ Features

* ✅ Reads job URLs from Excel file
* ✅ Extracts only the URL column (ignores other columns)
* ✅ Opens URLs using Selenium WebDriver
* ✅ Captures screenshots automatically
* ✅ Saves screenshots locally
* ✅ Handles invalid or broken URLs gracefully
* ✅ Continues execution even if one URL fails
* ✅ Sends email with:

    * Successful URLs
    * Failed URLs with reasons
    * Screenshot attachments
* ✅ Clean logging with user-friendly messages

---

## 🧠 Architecture

The project follows a clean, service-based architecture:

* **ExcelService** → Reads URLs from Excel file
* **ScreenshotService** → Handles browser automation and screenshot capture
* **EmailService** → Sends results via email
* **AgentService** → Orchestrates the overall workflow

---

## 🛠 Tech Stack

* Java 17
* Spring Boot
* Selenium WebDriver
* WebDriverManager (automatic driver setup)
* Apache POI (Excel processing)
* JavaMailSender (email service)

---

## 📂 Project Structure

```
job-screenshot-agent/
│
├── src/main/java/com/agent/
│   ├── config/
│   ├── service/
│   ├── model/
│   ├── exception/
│   └── JobScreenshotAgentApplication.java
│
├── src/main/resources/
│   ├── application.properties
│   └── option1_job_links.xlsx
│
├── screenshots/
├── pom.xml
└── README.md
```

---

## 🚀 How to Run

### 1️⃣ Clone the repository

```
git clone <your-repository-link>
cd job-screenshot-agent
```

---

### 2️⃣ Configure Email

Open `application.properties` and update:

```
spring.mail.username=YOUR_EMAIL@gmail.com
spring.mail.password=YOUR_APP_PASSWORD
```

👉 Use Gmail App Password (not your actual password)

---

### 3️⃣ Add Excel File

Place the Excel file in:

```
src/main/resources/option1_job_links.xlsx
```

---

### 4️⃣ Run the Application

```
mvn spring-boot:run
```

---

## 📊 Output

### ✔ Terminal Output

```
🚀 Starting Job Screenshot Agent...

🔄 Processing URL: https://example.com
✅ Success: https://example.com

🔄 Processing URL: https://invalid-url.com
❌ Failed: https://invalid-url.com → Invalid URL or domain not reachable

📧 Sending email with results...
🎉 Job completed successfully!
```

---

### ✔ Email Output

```
=== SUCCESS ===
<list of successful URLs>

=== FAILED ===
<list of failed URLs with reasons>
```

---

### ✔ Files Generated

* Screenshots saved in `/screenshots`
* Email with attachments (screenshots)

---

## ⚠️ Error Handling

The system is designed to handle failures gracefully:

* Each URL is processed independently
* Invalid URLs are skipped
* Errors are logged clearly
* Processing continues for remaining URLs

Example error:

```
Invalid URL or domain not reachable
```

---

## 🏆 Key Highlights

* Fault-tolerant system design
* Clean and modular architecture
* Meaningful logging (user-friendly + debug support)
* Real-world backend implementation
* No manual driver setup (WebDriverManager used)

---

## 🔮 Future Improvements

* Parallel processing (multi-threading)
* Retry mechanism for failed URLs
* Cloud storage integration (AWS S3)
* REST API trigger instead of command-line execution
* HTML email formatting

---

## 👨‍💻 Author

**Manikandan S**

---

## 📬 Submission Notes

This project was developed as part of an engineering assignment.

The system demonstrates:

* Automation
* Error handling
* Clean backend architecture
* Real-world problem-solving approach
