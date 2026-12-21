# 🔧 WheelAssist

A full-stack vehicle service management platform that digitizes the complete vehicle servicing workflow, from service booking and mechanic assignment to invoice generation and online payment.

## 🚀 Live Demo

**[Launch WheelAssist](http://65.2.180.227:8080/)**

Deployed on AWS EC2 with a cloud-hosted MySQL database.

## ✨ Key Features

### Customer
- Vehicle registration and management
- Online service booking and repair status tracking
- GST-inclusive invoices and online payments
- Automated invoice receipts via email

### Mechanic
- Work order management
- Job card creation and service updates
- Spare parts and labour cost management
- Tax invoice generation

### Admin
- Manage users, vehicles and work orders
- Monitor service center operations

## 🛠️ Tech Stack

| Layer | Technologies |
|---|---|
| Frontend | React, Vite, CSS, Fetch API |
| Backend | Java 21, Spring Boot, REST APIs |
| Database | MySQL, Spring Data JPA, Hibernate |
| Security | Spring Security, JWT, BCrypt |
| Payment | Razorpay, Payment Microservice |
| Email | Spring Mail, JavaMailSender |
| Deployment | AWS EC2, Ubuntu, Aiven Cloud MySQL |
| Tools | Maven, Git, GitHub, Postman |

## 🏗️ System Architecture

```mermaid
flowchart TD
    A[React Frontend] --> B[WheelAssist Service :8080]
    B <--> C[Payment Service :8081]
    B --> D[(WheelAssist DB)]
    C --> E[(Payment DB)]
    C <--> F[Razorpay]
    B --> G[Email Service]
```

The application consists of a core Spring Boot service and an independently deployable payment microservice communicating through REST APIs.

## 🔄 Application Workflow

1. Customer registers a vehicle and books a service.
2. Mechanic accepts the work order and creates a job card.
3. Mechanic records spare parts, labour costs and service details.
4. A GST-inclusive invoice is generated.
5. Customer completes payment through Razorpay.
6. Payment is verified, invoice status is updated and an email receipt is sent.

## 🔐 Security

- JWT-based authentication
- Role-based access control
- BCrypt password hashing
- Internal API key authentication between services
- Razorpay payment signature verification
- Environment-based credential management

## ☁️ Cloud Deployment

- AWS EC2 running Ubuntu
- React production build integrated into Spring Boot
- Independently deployed main and payment services
- Cloud-hosted MySQL database using Aiven
- Systemd-based service management

## 📸 Screenshots

<p align="center">
  <img src="Project%20Docs/Screenshots/login.png" width="750" alt="Login Page"/>
</p>

| Customer Dashboard | Mechanic Dashboard |
|---|---|
| ![Customer](Project%20Docs/Screenshots/customer-dashboard.png) | ![Mechanic](Project%20Docs/Screenshots/mechanic-dashboard.png) |

| Job Card | Tax Invoice |
|---|---|
| ![Job Card](Project%20Docs/Screenshots/job-card-parts.png) | ![Invoice](Project%20Docs/Screenshots/invoice.png) |

---

Developed as a CDAC final project, demonstrating Java full-stack development, REST API integration, microservice communication, payment processing and cloud deployment.
