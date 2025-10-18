# 📱 Phone Shop E-commerce Application

Một ứng dụng e-commerce Java Spring Boot với giao diện web đẹp mắt và hiện đại. Ứng dụng này đã được hoàn thiện và chạy thành công!

## ✨ Tính năng chính

- 🎨 **Giao diện đẹp mắt**: Responsive design với Bootstrap 5
- 📱 **Hiển thị sản phẩm**: Danh sách điện thoại với thông tin chi tiết
- 🔐 **Đăng nhập**: Modal đăng nhập với demo accounts
- 🧪 **API Demo**: Test các endpoint trực tiếp trên web
- ⚡ **Loading states**: Hiệu ứng loading mượt mà
- 📊 **Real-time data**: Dữ liệu sản phẩm được load từ API

## 🚀 Cách chạy ứng dụng

### Yêu cầu hệ thống
- Java 17 hoặc cao hơn
- Maven 3.6 hoặc cao hơn

### Các bước chạy ứng dụng

1. **Mở terminal/command prompt và chạy:**
   ```bash
   mvn spring-boot:run
   ```

2. **Mở trình duyệt và truy cập:**
   ```
   http://localhost:8080
   ```

3. **Demo accounts:**
   - User: `demo` / `demo123`
   - Admin: `admin` / `admin123`

## 🌐 Các endpoint API

- `GET /` - Trang chủ với thông tin ứng dụng
- `GET /products` - Danh sách sản phẩm (5 điện thoại)
- `GET /products/{id}` - Chi tiết sản phẩm theo ID
- `POST /auth/login` - Đăng nhập người dùng
- `GET /test` - Test endpoint với thông tin hệ thống

## 🎯 Giao diện web

Trang web bao gồm:

1. **Hero Section**: Giới thiệu với gradient đẹp mắt
2. **Products Section**: Hiển thị danh sách sản phẩm với loading animation
3. **Features Section**: 6 tính năng nổi bật của cửa hàng
4. **API Demo Section**: Test các API endpoint trực tiếp
5. **Login Modal**: Form đăng nhập với validation
6. **Footer**: Thông tin liên hệ và công nghệ

## 🛠️ Công nghệ sử dụng

- **Backend**: Java 17, Spring Boot 3.2.0
- **Frontend**: HTML5, CSS3, JavaScript ES6+, Bootstrap 5
- **Build Tool**: Maven
- **API**: REST API với JSON responses

## 🎯 Design Patterns Demonstrated

### 1. Singleton Pattern - LoginService
**Location**: `src/main/java/com/example/phone_shop/pattern/singleton/`

- **LoginServiceSingleton**: Pure OOP singleton with thread-safe double-checked locking
- **LoginService**: Spring service that wraps the singleton for DI integration
- **Why Singleton?**: Ensures single instance of login service across the application, maintains user session state, and provides centralized authentication management

**Key Features**:
- Private constructor prevents direct instantiation
- Static volatile instance for thread safety
- Double-checked locking for performance optimization
- Spring DI integration for seamless usage

### 2. Strategy Pattern - Payment Methods
**Location**: `src/main/java/com/example/phone_shop/pattern/strategy/`

- **PaymentStrategy**: Interface defining payment processing contract
- **MomoPaymentStrategy**: MoMo wallet payment implementation
- **CodPaymentStrategy**: Cash on Delivery implementation
- **VisaPaymentStrategy**: Visa card payment implementation
- **PaymentContext**: Context class for strategy selection and execution

**Key Features**:
- Runtime payment method selection
- Extensible payment system (easy to add new methods)
- Validation for each payment type
- Simulated payment processing with realistic delays

### 3. Decorator Pattern - Promotion Rules
**Location**: `src/main/java/com/example/phone_shop/pattern/decorator/`

- **PricedOrder**: Interface for order pricing calculations
- **BasePricedOrder**: Base component without promotions
- **PercentageDiscountDecorator**: Percentage-based discounts
- **AmountOffDecorator**: Fixed amount discounts
- **ShippingFeeDiscountDecorator**: Shipping fee discounts

**Key Features**:
- Stackable promotions (multiple decorators can be applied)
- Dynamic promotion application based on order value
- Detailed pricing breakdown with descriptions
- Flexible promotion rules with minimum order requirements

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher
- Git

### Installation & Setup

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd phone-shop
   ```

2. **Build the application**
   ```bash
   mvn clean compile
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - Application: http://localhost:8080
   - H2 Console: http://localhost:8080/h2-console
     - JDBC URL: `jdbc:h2:mem:phoneshop`
     - Username: `sa`
     - Password: (leave empty)

### Demo Credentials

| Role | Username | Password |
|------|----------|----------|
| User | demo | demo123 |
| Admin | admin | admin123 |

## 📚 API Endpoints

### Authentication
- `POST /auth/login` - User login
- `POST /auth/logout` - User logout
- `GET /auth/me` - Get current user info
- `GET /auth/admin` - Check admin status

### Products
- `GET /products` - Get all products
- `GET /products/{id}` - Get product by ID
- `GET /products/in-stock` - Get in-stock products
- `GET /products/search?name={name}` - Search products
- `GET /products/price-range?minPrice={min}&maxPrice={max}` - Filter by price range
- `POST /products` - Create product (Admin)
- `PUT /products/{id}` - Update product (Admin)
- `DELETE /products/{id}` - Delete product (Admin)

### Orders
- `GET /orders` - Get all orders (Admin)
- `GET /orders/{id}` - Get order by ID
- `GET /orders/my-orders` - Get current user's orders
- `POST /orders/preview` - Preview order with promotions
- `POST /orders` - Create new order
- `POST /orders/checkout` - Checkout with payment
- `GET /orders/payment-methods` - Get available payment methods
- `PUT /orders/{id}/status` - Update order status (Admin)

## 🧪 Testing

### Run All Tests
```bash
mvn test
```

### Run Specific Test Classes
```bash
# Test Singleton pattern
mvn test -Dtest=LoginServiceTest

# Test Strategy pattern
mvn test -Dtest=PaymentStrategyTest

# Test Decorator pattern
mvn test -Dtest=PromotionDecoratorTest
```

### Test Coverage
The application includes comprehensive unit tests for all design patterns:
- **Singleton Pattern Tests**: Verify single instance creation, thread safety, and state management
- **Strategy Pattern Tests**: Test all payment strategies, validation, and context selection
- **Decorator Pattern Tests**: Verify promotion stacking, edge cases, and description chains

## 💡 Sample API Usage

### 1. Login
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "demo", "password": "demo123"}'
```

### 2. Get Products
```bash
curl http://localhost:8080/products
```

### 3. Preview Order with Promotions
```bash
curl -X POST http://localhost:8080/orders/preview \
  -H "Content-Type: application/json" \
  -d '[
    {
      "product": {"id": 1},
      "quantity": 2,
      "unitPrice": 999.99,
      "totalPrice": 1999.98
    }
  ]'
```

### 4. Checkout with MoMo Payment
```bash
curl -X POST http://localhost:8080/orders/checkout \
  -H "Content-Type: application/json" \
  -d '{
    "order": {
      "id": 1,
      "totalAmount": 1999.98
    },
    "paymentMethod": "MOMO",
    "momoPhoneNumber": "0123456789"
  }'
```

## 🔧 Configuration

### Development Profile (application-dev.yml)
- H2 in-memory database
- H2 console enabled
- SQL logging enabled
- Demo data seeding

### Production Profile (application-prod.yml)
- PostgreSQL database
- Disabled SQL logging
- Environment variable configuration

### Environment Variables (Production)
```bash
DB_USERNAME=phoneshop
DB_PASSWORD=your_password
ADMIN_USERNAME=admin
ADMIN_PASSWORD=your_admin_password
```

## 🏗️ Project Structure

```
src/
├── main/
│   ├── java/com/example/phone_shop/
│   │   ├── config/                 # Configuration classes
│   │   ├── controller/             # REST controllers
│   │   ├── domain/                 # JPA entities
│   │   ├── dto/                    # Data Transfer Objects
│   │   ├── pattern/                # Design pattern implementations
│   │   │   ├── singleton/          # Singleton pattern
│   │   │   ├── strategy/           # Strategy pattern
│   │   │   └── decorator/          # Decorator pattern
│   │   ├── repository/             # JPA repositories
│   │   └── service/                # Business logic services
│   └── resources/
│       ├── templates/              # Thymeleaf templates
│       └── application*.yml        # Configuration files
└── test/
    └── java/com/example/phone_shop/
        ├── pattern/                # Design pattern tests
        └── service/                # Service tests
```

## 🎨 Admin UI

The application includes a basic admin interface accessible at:
- **Login**: http://localhost:8080/auth/login
- **Dashboard**: http://localhost:8080/admin/dashboard
- **Products**: http://localhost:8080/admin/products
- **Orders**: http://localhost:8080/admin/orders

## 🔄 Adding New Features

### Adding a New Payment Strategy

1. **Create the strategy class**:
   ```java
   @Component
   public class PayPalPaymentStrategy implements PaymentStrategy {
       @Override
       public PaymentResult pay(Order order, PaymentRequest request) {
           // Implementation
       }
       
       @Override
       public String getPaymentMethod() {
           return "PAYPAL";
       }
       
       @Override
       public boolean validateRequest(PaymentRequest request) {
           // Validation logic
       }
   }
   ```

2. **Add to PaymentRequest DTO**:
   ```java
   private String paypalEmail;
   ```

3. **The PaymentContext will automatically discover and register the new strategy**

### Adding a New Promotion Decorator

1. **Create the decorator class**:
   ```java
   public class BuyOneGetOneDecorator implements PricedOrder {
       private final PricedOrder wrappedOrder;
       private final String promotionName;
       
       // Implementation
   }
   ```

2. **Apply in OrderService**:
   ```java
   // Add to applyPromotions method
   if (shouldApplyBuyOneGetOne(order)) {
       pricedOrder = new BuyOneGetOneDecorator(pricedOrder, "Buy One Get One");
   }
   ```

## 🐛 Troubleshooting

### Common Issues

1. **Port 8080 already in use**:
   ```bash
   # Change port in application.yml
   server:
     port: 8081
   ```

2. **Database connection issues**:
   - Check H2 console access
   - Verify database configuration
   - Check for conflicting database instances

3. **Maven build issues**:
   ```bash
   mvn clean install -DskipTests
   ```

## 📈 Performance Considerations

- **Singleton Pattern**: Thread-safe implementation with minimal performance overhead
- **Strategy Pattern**: Runtime strategy selection with O(1) lookup time
- **Decorator Pattern**: Efficient promotion stacking with lazy evaluation
- **Database**: JPA with connection pooling and query optimization
- **Caching**: Consider adding Redis for session management in production

## 🔒 Security Features

- **Password Encryption**: BCrypt password hashing
- **Input Validation**: Comprehensive request validation
- **SQL Injection Protection**: JPA parameterized queries
- **CSRF Protection**: Disabled for REST API (can be enabled for web forms)

## 📝 License

This project is created for educational purposes to demonstrate design patterns in Java Spring Boot applications.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Implement your changes
4. Add tests for new functionality
5. Submit a pull request

## 📞 Support

For questions or issues:
- Create an issue in the repository
- Check the troubleshooting section
- Review the test cases for usage examples

---

**Happy Coding! 🚀**

This application serves as a comprehensive example of how to implement and integrate multiple design patterns in a real-world Spring Boot application. Each pattern is clearly documented and tested, making it an excellent learning resource for understanding design patterns in practice.
