# HeritageLoom Backend — Setup Guide
## Eclipse IDE + MySQL Workbench

---

## Project Structure

```
heritageloom-backend/
├── pom.xml
├── database_setup.sql
├── README.md
└── src/
    └── main/
        ├── java/com/heritageloom/
        │   ├── HeritageLoomApplication.java       ← Main entry point
        │   ├── config/
        │   │   ├── CorsConfig.java                ← Allows React frontend
        │   │   ├── DataSeeder.java                ← Auto-inserts demo data
        │   │   └── SecurityConfig.java            ← Disables auth (dev mode)
        │   ├── controller/
        │   │   ├── AuthController.java            ← /api/auth/login & signup
        │   │   ├── ProductController.java         ← /api/products
        │   │   ├── OrderController.java           ← /api/orders
        │   │   └── UserController.java            ← /api/users
        │   ├── dto/
        │   │   ├── ApiResponse.java
        │   │   ├── AuthRequest.java
        │   │   ├── AuthResponse.java
        │   │   ├── OrderRequest.java
        │   │   └── SignupRequest.java
        │   ├── model/
        │   │   ├── User.java
        │   │   ├── Product.java
        │   │   └── Order.java
        │   ├── repository/
        │   │   ├── UserRepository.java
        │   │   ├── ProductRepository.java
        │   │   └── OrderRepository.java
        │   └── service/
        │       ├── AuthService.java
        │       ├── ProductService.java
        │       └── OrderService.java
        └── resources/
            └── application.properties
```

---

## Step 1 — Set Up MySQL Workbench

1. Open **MySQL Workbench**
2. Connect to your local MySQL server
3. Open a new SQL tab and paste the contents of `database_setup.sql`
4. Run the script (click the ⚡ button or press `Ctrl+Shift+Enter`)
5. This creates the `heritageloom_db` database

---

## Step 2 — Configure Your Database Password

Open `src/main/resources/application.properties` and update:

```properties
spring.datasource.username=root
spring.datasource.password=your_password_here   ← CHANGE THIS
```

Replace `your_password_here` with your actual MySQL root password.

---

## Step 3 — Import into Eclipse

1. Open **Eclipse IDE**
2. Go to **File → Import → Maven → Existing Maven Projects**
3. Click **Browse** and select the `heritageloom-backend` folder
4. Click **Finish**
5. Eclipse will automatically download all dependencies from Maven
   (this may take a minute on first import)

---

## Step 4 — Run the Application

1. In Eclipse, open `HeritageLoomApplication.java`
2. Right-click → **Run As → Spring Boot App**
3. You should see in the console:
   ```
   ✅ Demo users seeded.
   ✅ Sample products seeded.
   Started HeritageLoomApplication on port 8080
   ```

---

## Step 5 — Test the API

Open your browser or use any REST client and test:

| Method | URL | Description |
|--------|-----|-------------|
| GET    | http://localhost:8080/api/products | All products |
| GET    | http://localhost:8080/api/products/1 | Product by ID |
| POST   | http://localhost:8080/api/auth/login | Login |
| POST   | http://localhost:8080/api/auth/signup | Create account |
| GET    | http://localhost:8080/api/orders | All orders (Admin) |

### Test Login (POST /api/auth/login):
```json
{
  "email": "admin@heritageloom.com",
  "password": "admin123"
}
```

### Expected Response:
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "id": 3,
    "name": "Admin User",
    "email": "admin@heritageloom.com",
    "role": "Admin"
  }
}
```

---

## Demo Accounts (match your React frontend exactly)

| Email | Password | Role |
|-------|----------|------|
| buyer@heritageloom.com | buyer123 | Buyer |
| artisan@heritageloom.com | artisan123 | Artisan |
| admin@heritageloom.com | admin123 | Admin |
| marketer@heritageloom.com | marketer123 | Marketing Specialist |

---

## API Endpoints Summary

### Auth
- `POST /api/auth/login` — Login with email & password
- `POST /api/auth/signup` — Create new account

### Products
- `GET    /api/products` — Get all products (optional: `?search=banarasi`)
- `GET    /api/products/{id}` — Get product by ID
- `GET    /api/products/in-stock` — Only in-stock items
- `POST   /api/products` — Create product (Admin/Artisan)
- `PUT    /api/products/{id}` — Update product (Admin/Marketer)
- `DELETE /api/products/{id}` — Delete product (Admin)

### Orders
- `POST /api/orders` — Place order
- `GET  /api/orders` — All orders (Admin)
- `GET  /api/orders/user/{userId}` — Orders by buyer
- `PUT  /api/orders/{id}/status?status=SHIPPED` — Update status
- `PUT  /api/orders/{id}/cancel` — Cancel order

### Users
- `GET    /api/users` — All users (Admin)
- `GET    /api/users/{id}` — User by ID
- `DELETE /api/users/{id}` — Delete user (Admin)

---

## Connecting the React Frontend

In your React frontend, replace the `DEMO_ACCOUNTS` logic in `SignInModal.jsx` with a real API call:

```javascript
// Replace the setTimeout mock in handleSubmit with:
const res = await fetch('http://localhost:8080/api/auth/login', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({ email: form.email, password: form.password })
});
const data = await res.json();
if (data.success) {
  onLogin(data.data);  // data.data = { id, name, email, role }
  onClose();
} else {
  setError(data.message);
}
```

---

## Troubleshooting

**"Access denied for user 'root'"**
→ Check your MySQL password in `application.properties`

**"Communications link failure"**
→ Make sure MySQL server is running in MySQL Workbench

**"Port 8080 already in use"**
→ Change `server.port=8081` in `application.properties`

**Eclipse can't find dependencies**
→ Right-click project → Maven → Update Project → OK
