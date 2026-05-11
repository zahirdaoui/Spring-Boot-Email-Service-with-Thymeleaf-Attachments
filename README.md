# 📧 Email Sending System - Spring Boot

This project is a **Spring Boot-based Email Sending System** that provides a complete solution for sending emails with support for **plain text, HTML templates using Thymeleaf, and file attachments**. It is built using a clean layered architecture (Controller → Service → Service Implementation) to ensure scalability, maintainability, and separation of concerns.

---

## 🚀 Project Overview

The system allows users to send emails through a REST API. It supports dynamic email content generation using Thymeleaf templates and secure SMTP configuration via Spring Mail.

The project is designed to be easily extendable for production use cases such as notifications, password resets, and automated messaging systems.

---

## ✨ Key Features

- 📩 Send simple text emails
- 🎨 Send rich HTML emails using Thymeleaf templates
- 📎 Support file attachments (PDF, images, documents)
- 🧩 Clean architecture (Controller / Service / ServiceImpl)
- 🔐 SMTP configuration for secure email delivery
- ⚡ Multipart request support for file upload
- 🌍 UTF-8 encoding support for international characters

---

## 🏗️ Architecture

The project follows a standard layered architecture:
