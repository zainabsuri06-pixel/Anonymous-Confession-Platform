# Unsent – Anonymous Confession Platform

**Software Engineering Course Project**  
**Students:** Duha Azeem (F25CSC018) · Zainab Khan (F25CSCS022)  
**Institution:** [Your University]  
**Date:** November 2026

A safe, anonymous space for students to share thoughts, secrets and worries without revealing their identity. Every confession is automatically screened; risky content is held for human moderators.

---

## Repository Structure

```
Anonymous_Confession_Platform/
├── web/                          # Working web prototype (HTML + CSS + JS)
│   ├── index.html
│   ├── style.css
│   ├── app.js
│   ├── core.js                   # Pure logic (unit-tested)
│   └── tests.js                  # 25 automated unit tests
├── java/                         # Console program demonstrating DSA
│   └── ConfessionDSA.java
├── docs/
│   ├── report/                   # Full Software Engineering project report
│   │   └── Anonymous_Confession_Platform_Report.docx
│   ├── srs/                      # Software Requirements Specification
│   │   └── SRS_Anonymous_Confession_Platform.md
│   ├── tools/                    # Tools & Technologies documentation
│   │   └── Tools_and_Technologies.md
│   ├── diagrams/                 # UML diagrams (placeholders + descriptions)
│   └── Anonymous_Confession_Platform_Website.html  # Project landing page
├── screenshots/                  # UI screenshots
├── Paid_Tools_Links.txt          # (None used – file included for checklist)
└── README.md                     # This file
```

---

## 1. How to Run the Web Application

1. Clone or download this repository.
2. Open `web/index.html` in any modern browser (Chrome, Firefox, Edge, Safari).
   - **No installation, no build step, no server required.**
3. The application stores data in the browser’s `localStorage` (single-browser prototype).

### Staff / Moderator Access
Click the **Staff** link in the top navigation.

| Role       | Username    | Password   |
|------------|-------------|------------|
| Admin      | `admin`     | `admin123` |
| Moderator  | `moderator` | `mod123`   |

- Moderators can review held posts, process reports and restore removed posts.
- Admins additionally see the **Analytics** tab.

Use the **“Reset demo data”** button at the bottom of the page to restore the sample confessions.

---

## 2. How to Run the Unit Tests

```bash
cd web
node tests.js
```

Expected output: **`25 passed, 0 failed`**

---

## 3. How to Run the Java Console Program

```bash
cd java
java ConfessionDSA.java
```

(or compile first: `javac ConfessionDSA.java && java ConfessionDSA`)

The menu demonstrates:
- ArrayList for confessions
- Linear & Binary search by ID
- Bubble sort by likes
- Queue (FIFO) for reports
- Stack (LIFO) for delete / restore

---

## 4. Key Features

- Anonymous posting (university + category + text, max 1000 characters)
- Automatic content filter (profanity, emails, phone numbers, self-harm language)
- Public feed with keyword search, university/category filters and sort (newest / most liked)
- Likes (one per browser) and moderated replies
- Report system (FIFO queue)
- Author self-deletion via one-time 8-character secret code (only salted hash stored)
- Staff dashboard: Under Review, Reports, Removed, Analytics (admin only)
- Responsive design + light/dark mode support

---

## 5. Documentation Deliverables

| Deliverable                        | Location                                      |
|------------------------------------|-----------------------------------------------|
| Complete working project           | `web/` + `java/`                              |
| Project report                     | `docs/report/Anonymous_Confession_Platform_Report.docx` |
| Software Requirements Specification| `docs/srs/SRS_Anonymous_Confession_Platform.md` |
| Tools & Technologies               | `docs/tools/Tools_and_Technologies.md`        |
| Paid tools declaration             | `Paid_Tools_Links.txt`                        |
| UML diagrams description           | Inside the report + `docs/diagrams/`          |
| Project landing page               | `docs/Anonymous_Confession_Platform_Website.html` |

---

## 6. Privacy & Security Notes

- No real names or profiles are collected or displayed.
- “Anonymous” does **not** mean untraceable (IP addresses would be visible in a real deployment).
- Delete codes are stored only as salted hashes.
- All user text is rendered as plain text (XSS protection).
- Staff credentials are client-side **for demonstration only**. A production system must use server-side authentication.

---

## 7. Future Work (from the report)

- Spring Boot / Node.js backend + MySQL
- Server-side staff authentication
- Larger multilingual word lists + ML classifier (always with human review)
- Manage Users screen
- Cross-device / accessibility testing

---

## Licence

This project is submitted for academic evaluation only.  
© 2026 Duha Azeem & Zainab Khan.
