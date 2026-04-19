# N11 Bootcamp — Modular Payment Architecture

> A scalable, multi-provider Java payment system built for the **N11 Bootcamp** program, showcasing the Strategy Pattern, SOLID principles, and clean code practices used in enterprise-level e-commerce systems.

---

## 📋 Table of Contents

- [About](#about)
- [Supported Payment Providers](#supported-payment-providers)
- [Architecture](#architecture)
- [Design Patterns & SOLID](#design-patterns--solid)
- [Package Structure](#package-structure)
- [How It Works](#how-it-works)
- [Setup & Running](#setup--running)
- [Adding a New Payment Provider](#adding-a-new-payment-provider)
- [Technologies](#technologies)

---

<a id="about"></a>
## 🎯 About

This project solves the **multi-provider payment** problem common in real-world e-commerce systems. The architecture is designed to follow the **Open/Closed Principle (OCP)** — adding a new payment method requires no changes to existing code.

### Key Features

- ✅ 4 payment provider integrations (Garanti POS, Apple Pay, Google Pay, N11 Wallet)
- ✅ Strategy-based client resolution (type-safe, via `instanceof`)
- ✅ Centralized error handling and structured logging
- ✅ Provider-specific request/response objects
- ✅ Immutable `PaymentResult` record for success/error outcomes
- ✅ Easily extensible architecture

---

<a id="supported-payment-providers"></a>
## 💳 Supported Payment Providers

| Provider | Client Class | Request Type | Authentication |
|---|---|---|---|
| **Garanti POS** | `GarantiPosPaymentClient` | `GarantiPaymentRequest` | Auth Token |
| **Apple Pay** | `ApplePaymentClient` | `ApplePaymentRequest` | Merchant ID + Password |
| **Google Pay** | `GooglePaymentClient` | `GooglePaymentRequest` | — |
| **N11 Wallet** | `N11WalletPaymentClient` | `N11WalletPaymentRequest` | — |

---

<a id="architecture"></a>
## 🏛️ Architecture

```
User (Main)
    │
    ▼
PaymentManagerService          ← Orchestrator
    │
    ├── supports() check       ← Select the right client
    │
    ▼
IPaymentClient                 ← Strategy interface
    │
    ├── AbstractPaymentClient  ← Shared logic (type safety)
    │       │
    │       ├── GarantiPosPaymentClient
    │       ├── ApplePaymentClient
    │       ├── GooglePaymentClient
    │       └── N11WalletPaymentClient
    │
    ▼
IPaymentResponse               ← Response interface
    │
    └── PaymentResult (record) ← Final outcome
```

### Call Flow Diagram

```
makePayment(user, request)
        │
        ▼
  getPaymentClient(request)
        │
        ├── [For each client] client.supports(request)?
        │           │
        │        YES│                      NO
        │           ▼                      │
        │      Client selected        Next client
        │
        │    [No client found]
        │    PaymentClientNotFoundException
        │
        ▼
  client.makePayment(user, request)
        │
        ├── supports() guard (AbstractPaymentClient)
        │       └── Fails: UnsupportablePaymentRequestException
        │
        ▼
  processPayment(user, typedRequest)
        │
        ▼
  IPaymentResponse → PaymentResult.success(transactionId)
                          or
                     PaymentResult.error(message)
```

---

<a id="design-patterns--solid"></a>
## 🧩 Design Patterns & SOLID

### Strategy Pattern

Each payment provider implements the `IPaymentClient` interface. `PaymentManagerService` decides at runtime which provider to use via the `supports()` method. This means:

- Adding a new provider **does not break** any existing code
- Providers are **completely independent** of each other
- Every client is **individually testable**

### SOLID Principles

| Principle | How It's Applied |
|---|---|
| **S** — Single Responsibility | Each client manages only its own provider logic |
| **O** — Open/Closed | New providers are added without modifying existing classes |
| **L** — Liskov Substitution | All clients are interchangeable via `IPaymentClient` |
| **I** — Interface Segregation | `IPaymentRequest` and `IPaymentResponse` are separate contracts |
| **D** — Dependency Inversion | `PaymentManagerService` depends on interfaces, not concrete classes |

### Template Method Pattern

`AbstractPaymentClient` defines the general flow in `makePayment()` (type guard), delegating the actual business logic to subclasses via `processPayment()`.

---

<a id="package-structure"></a>
## 📁 Package Structure

```
src/main/java/com/n11/mustafaemreucakli/
│
├── Main.java                              # Entry point with example payment scenarios
│
├── authentication/
│   └── User.java                          # Authenticated user model
│
├── client/
│   └── payment/
│       ├── IPaymentClient.java            # Payment client strategy interface
│       ├── AbstractPaymentClient.java     # Common flow & type-safe dispatch
│       ├── GarantiPosPaymentClient.java   # Garanti Bank POS integration
│       ├── ApplePaymentClient.java        # Apple Pay integration
│       ├── GooglePaymentClient.java       # Google Pay integration
│       ├── N11WalletPaymentClient.java    # N11 Digital Wallet integration
│       │
│       ├── request/
│       │   ├── IPaymentRequest.java       # Marker interface for requests
│       │   ├── AbstractPaymentRequest.java# Shared fields (amount, currency)
│       │   ├── GarantiPaymentRequest.java # Card details request
│       │   ├── ApplePaymentRequest.java   # Apple Pay token request
│       │   ├── GooglePaymentRequest.java  # Google account + token request
│       │   ├── N11WalletPaymentRequest.java
│       │   └── CurrencyType.java          # Currency enum (TRY, USD, EUR, GBP)
│       │
│       └── response/
│           ├── IPaymentResponse.java      # Response interface (transactionId)
│           ├── GarantiPaymentResponse.java
│           ├── ApplePaymentResponse.java
│           ├── GooglePaymentResponse.java
│           └── N11WalletPaymentResponse.java
│
├── data/
│   └── PaymentResult.java                 # Immutable result record (success/error)
│
├── exception/
│   ├── PaymentClientNotFoundException.java
│   └── UnsupportablePaymentRequestException.java
│
└── service/
    └── PaymentManagerService.java         # Central payment orchestration service
```

---

<a id="how-it-works"></a>
## ⚙️ How It Works

### 1. Registering Clients

```java
Set<IPaymentClient> SUPPORTED_CLIENTS = Set.of(
    new GarantiPosPaymentClient("n11-garanti-token"),
    new ApplePaymentClient("n11", "Abc123456**"),
    new GooglePaymentClient(),
    new N11WalletPaymentClient()
);

PaymentManagerService paymentManagerService = new PaymentManagerService(SUPPORTED_CLIENTS);
```

### 2. Creating a Payment Request

```java
// Credit card payment via Garanti POS
GarantiPaymentRequest request = new GarantiPaymentRequest(
    BigDecimal.valueOf(1999.99),
    CurrencyType.TRY,
    "Card Holder Name",
    "5105105105105100",  // card number
    "06",                // expiry month
    "2036",              // expiry year
    "346"                // CVV
);

PaymentResult result = paymentManagerService.makePayment(user, request);
```

---

<a id="setup--running"></a>
## 🚀 Setup & Running

### Prerequisites

- Java 17+
- Apache Maven 3.8+

### Clone the Repository

```bash
git clone <repo-url>
cd N11-Bootcamp
```

### Build

```bash
mvn clean compile
```

### Run

```bash
mvn exec:java -Dexec.mainClass="com.n11.mustafaemreucakli.Main"
```

### Run via IDE

Open `Main.java` and click the ▶ button next to the `main` method (IntelliJ IDEA).

---

<a id="adding-a-new-payment-provider"></a>
## ➕ Adding a New Payment Provider

Adding a new payment method takes just **3 steps** — no existing classes are modified.

### Step 1: Create a Request Class

```java
public class AkbankPaymentRequest extends AbstractPaymentRequest {
    private final String ibanNo;

    public AkbankPaymentRequest(BigDecimal amount, CurrencyType currency, String ibanNo) {
        super(amount, currency);
        this.ibanNo = ibanNo;
    }

    public String getIbanNo() { return ibanNo; }
}
```

### Step 2: Create a Response Class

```java
public class AkbankPaymentResponse implements IPaymentResponse {
    private final String transactionId;

    public AkbankPaymentResponse(String transactionId) {
        this.transactionId = transactionId;
    }

    @Override
    public String getTransactionId() { return transactionId; }
}
```

### Step 3: Create the Client Class

```java
public class AkbankPaymentClient
        extends AbstractPaymentClient<AkbankPaymentRequest, AkbankPaymentResponse> {

    @Override
    public boolean supports(IPaymentRequest request) {
        return request instanceof AkbankPaymentRequest;
    }

    @Override
    protected AkbankPaymentResponse processPayment(User user, AkbankPaymentRequest request) {
        // Akbank business logic
        return new AkbankPaymentResponse("AKBANK-" + UUID.randomUUID());
    }
}
```

### Step 4: Register It (in Main)

```java
Set<IPaymentClient> SUPPORTED_CLIENTS = Set.of(
    // ... existing clients ...
    new AkbankPaymentClient()   // ← just add this
);
```

---

<a id="technologies"></a>
## 🛠️ Technologies

| Technology | Version | Purpose |
|---|---|---|
| **Java** | 17 | Programming language |
| **Apache Maven** | 3.8+ | Build & dependency management |
| **Java Records** | Java 16+ | Immutable `PaymentResult` data carrier |
| **Java Generics** | — | Type-safe `AbstractPaymentClient<T, R>` |
| **java.util.logging** | — | Built-in structured logging |

---

*This project was developed as part of the N11 Bootcamp training program.*
