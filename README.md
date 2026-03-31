#  Tamper Evident Logging System

##  Overview
This project is a Java-based **tamper-evident logging system** designed to simulate secure audit logging.
The primary goal is to ensure that log entries cannot be modified, deleted, or reordered without immediate detection, guaranteeing the integrity and reliability of the logs.

The system employs **cryptographic hash chaining (SHA-256)** to maintain the security linkage between consecutive logs.

---

##  Objective
- To implement a secure audit logging mechanism for capturing events like logins, transactions, or system activities.
- To detect any unauthorized tampering (modification, deletion, or reordering) in the log history.
- To fulfill the requirements of the Cybersecurity & Network Security Internship Assessment.

---

##  Technologies Used
- **Language:** Java (Core Java)
- **Cryptography:** SHA-256 (via `java.security.MessageDigest`)
- **Storage:** File Handling (`logs.txt`)

---

##  How It Works (System Design)

The tamper-evident mechanism operates as a continuous data chain. Each log entry is represented by a record containing:
- **Log ID**
- **Timestamp**
- **Event Type**
- **Description**
- **Previous Hash** (Cryptographic link to the preceding log)
- **Current Hash** (Authentication tag generated from the entry's data + Previous Hash)

**Mechanism:**
1. When a new event occurs, the system retrieves the `Current Hash` of the last recorded entry.
2. It constructs the new log entry, setting its `Previous Hash` to the retrieved value.
3. It computes the `Current Hash` for the new entry using SHA-256 over its contents.
4. The entry is securely appended to the end of the log sequence in `logs.txt`.

**Tamper Detection:**
If any log data is altered, its re-calculated hash will not match the stored `Current Hash`. Furthermore, because the next log relies on this hash as its `Previous Hash`, the entire chain breaks. The verification system sweeps through the chain, calculating and comparing hashes to detect:
- **Data modification:** Hash mismatch within an entry.
- **Log deletion:** Broken previous hash link between two entries.
- **Log reordering:** Sequential hash mismatch.

---

##  Features
- **Add Log Entries:** Provide an interface to securely append new events to the log chain.
- **Verify Log Integrity:** Confirm the integrity of the complete log history.
- **Tampering Detection:** Accurately identify the point at which tampering occurred (modified, deleted, or re-arranged entries).
- **Efficient & Scalable:** Designed to handle a large number of entries consistently.

---

##  Usage & Program Execution

```text
1. Add Log
2. Verify Logs
3. Exit

Choose option: 1
Enter Event Type: LOGIN
Enter Description: User logged in
Log Added Successfully!

Choose option: 1
Enter Event Type: PAYMENT
Enter Description: Payment of 500 done
Log Added Successfully!

Choose option: 2
All logs are valid. No tampering detected.

(If logs.txt is modified manually by a malicious actor)

Choose option: 2
Tampering detected at log 1 (data modified)
```

---

##  Project Structure

```text
TamperEvidentLogger/
│
├── src/
│   ├── LogEntry.java        # Represents a single log entry and hash processing
│   ├── LoggerSystem.java    # Handles file operations, chaining, and verification
│   └── Main.java            # Console UI and execution entry point
│
├── logs.txt                 # The secure log storage file
├── README.md                # Project documentation
└── Report.pdf               # Detailed implementation and analysis report
```

---

##  Setup Instructions (How to Run)

1. Clone the repository or download the source code.
2. Open the project in an IDE like **IntelliJ IDEA** or **Eclipse**.
3. Ensure you have **Java (JDK 8 or higher)** installed.
4. Compile the project.
5. Run the `Main.java` file located in the `src` directory.
6. Follow the on-screen menu to interact with the logging system.

---

##  Testing and Assumptions

**Assumptions & Limitations:**
- The system assumes the initial log file creation is secure.
- While it detects tampering, it does not currently restore lost data (requires external backups).
- It relies on simple file storage (`logs.txt`), which is suitable for demonstration but might be replaced by a secure database in an enterprise setting.

**Testing Scenarios:**
- **Normal Operation:** Adding sequential logs and verifying yields a `Valid` status.
- **Data Modification:** Altering a character in an existing log entry detects tampering at that specific log.
- **Log Deletion:** Removing a line from `logs.txt` breaks the chain, raising an alert during verification.
- **Log Reordering:** Swapping the position of two logs invalidates their subsequent `Previous Hash` links, which the verifier catches immediately.

---

##  Author
**Bhushan Khandait**
