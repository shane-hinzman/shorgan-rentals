# Shorgan Rentals Platform

A comprehensive, self-hosted rental property management platform built with Spring Boot, Vue.js, and PostgreSQL.

## Features

### For Property Managers/Admins
- **Property Listing Management** - Create, edit, and manage rental listings with photo galleries
- **Custom Application Forms** - Build dynamic application forms with custom questions
- **Application Review System** - Review, approve, or deny applications with automated email notifications
- **Tenant Management** - Track active tenants, lease terms, and rental history
- **Payment Processing** - Accept payments via credit cards, Apple Pay, cryptocurrency, and ACH bank transfers
- **Document Management** - Upload, manage, and track rental agreements and other documents
- **Messaging Center** - Communicate directly with applicants and tenants
- **Analytics Dashboard** - View key metrics, payment history, and rental statistics

### For Tenants/Applicants
- **Browse Listings** - View available properties with detailed information and photos
- **Online Applications** - Submit rental applications with required documentation
- **Secure Payments** - Pay rent using multiple payment methods
- **Document Access** - View and sign rental agreements electronically
- **Messaging** - Communicate with property managers
- **Payment History** - Track payment records and receipts

## Technology Stack

### Backend
- **Java 17** with **Spring Boot 3.2**
- **Spring Security** for authentication and authorization
- **Spring Data JPA** with Hibernate
- **PostgreSQL 15** database
- **Redis** for caching and real-time features
- **MinIO** for file storage (S3-compatible)
- **JWT** for stateless authentication
- **Stripe API** for payment processing
- **JavaMail** for email notifications

### Frontend
- **Vue 3** with Composition API
- **TypeScript** for type safety
- **Tailwind CSS** for modern, responsive UI
- **Pinia** for state management
- **Vue Router** for navigation
- **Axios** for API communication
- **Vuelidate** for form validation

### Infrastructure
- **Docker** and **Docker Compose** for containerization
- **Nginx** as reverse proxy and static file server
- **Let's Encrypt** for SSL/TLS certificates (production)

## Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                         Nginx (Reverse Proxy)                │
│                    SSL Termination / Load Balancer           │
└────────────┬──────────────────────────────────┬──────────────┘
             │                                  │
             ▼                                  ▼
┌────────────────────────┐          ┌─────────────────────────┐
│   Vue.js Frontend      │          │  Spring Boot Backend    │
│   - Public Pages       │◄────────►│  - REST API             │
│   - Admin Dashboard    │          │  - Business Logic       │
│   - Tenant Portal      │          │  - Authentication       │
└────────────────────────┘          └──────────┬──────────────┘
                                               │
                    ┌──────────────────────────┼──────────────────────────┐
                    │                          │                          │
                    ▼                          ▼                          ▼
         ┌──────────────────┐      ┌──────────────────┐      ┌──────────────────┐
         │   PostgreSQL     │      │      Redis       │      │      MinIO       │
         │   - User Data    │      │   - Cache        │      │  - Images        │
         │   - Listings     │      │   - Sessions     │      │  - Documents     │
         │   - Applications │      │   - Messages     │      │  - Files         │
         │   - Payments     │      │                  │      │                  │
         └──────────────────┘      └──────────────────┘      └──────────────────┘
```

## Security Features

- **Authentication**: JWT-based authentication with refresh tokens
- **Authorization**: Role-based access control (RBAC)
- **Password Security**: BCrypt hashing with salt
- **API Security**: CORS configuration, CSRF protection, rate limiting
- **Data Encryption**: TLS/SSL for data in transit, encrypted sensitive data at rest
- **Input Validation**: Server-side validation for all inputs
- **SQL Injection Prevention**: Parameterized queries via JPA
- **XSS Protection**: Content Security Policy headers
- **File Upload Security**: File type validation, virus scanning integration ready
- **Audit Logging**: Track all critical operations

## Database Schema

### Core Tables
- **users** - User accounts (admin, managers, tenants, applicants)
- **roles** - User roles and permissions
- **properties** - Rental property listings
- **property_images** - Property photo gallery
- **application_forms** - Custom application form templates
- **form_questions** - Dynamic questions for applications
- **applications** - Submitted rental applications
- **application_responses** - Applicant responses to questions
- **leases** - Active and past rental agreements
- **payments** - Payment transaction records
- **documents** - Stored document metadata
- **messages** - Internal messaging system
- **notifications** - Email and in-app notifications
- **audit_logs** - System activity tracking

## API Structure

### Public Endpoints
- `GET /api/public/properties` - List available properties
- `GET /api/public/properties/{id}` - Property details
- `POST /api/public/applications` - Submit application
- `POST /api/auth/login` - User login
- `POST /api/auth/register` - User registration

### Authenticated Endpoints
- `GET /api/applications` - List user's applications
- `GET /api/payments` - Payment history
- `POST /api/payments` - Submit payment
- `GET /api/messages` - User messages
- `POST /api/messages` - Send message
- `GET /api/documents` - User documents

### Admin Endpoints
- `POST /api/admin/properties` - Create property
- `PUT /api/admin/properties/{id}` - Update property
- `DELETE /api/admin/properties/{id}` - Delete property
- `GET /api/admin/applications` - Review applications
- `PUT /api/admin/applications/{id}/approve` - Approve application
- `PUT /api/admin/applications/{id}/deny` - Deny application
- `POST /api/admin/forms` - Create application form
- `GET /api/admin/analytics` - View dashboard analytics

## Payment Integration

### Supported Payment Methods
1. **Credit/Debit Cards** - Stripe Payment Intents API
2. **Apple Pay** - Stripe Apple Pay integration
3. **Cryptocurrency** - Integration-ready for providers like Coinbase Commerce or BTCPay
4. **ACH Bank Transfers** - Stripe ACH or Plaid integration

### Payment Flow
1. User initiates payment
2. Backend creates payment intent
3. Frontend collects payment method
4. Payment processed through gateway
5. Webhook confirms payment
6. Database updated, receipt emailed

## Getting Started

### Prerequisites
- Docker and Docker Compose installed
- 4GB+ RAM available
- Ports 80, 443, 5432, 6379, 9000 available

### Quick Start

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd shorgan-rentals
   ```

2. **Configure environment variables**
   ```bash
   cp .env.example .env
   # Edit .env with your configurations
   ```

3. **Start the application**
   ```bash
   docker-compose up -d
   ```

4. **Access the application**
   - Frontend: http://localhost
   - Backend API: http://localhost/api
   - Admin Panel: http://localhost/admin

5. **Default Admin Credentials**
   - Email: admin@shorgan.com
   - Password: (will be generated on first startup)

### Development Setup

#### Backend Development
```bash
cd backend
./mvnw spring-boot:run
```

#### Frontend Development
```bash
cd frontend
npm install
npm run dev
```

## Configuration

### Environment Variables

#### Backend Configuration
```env
# Database
POSTGRES_HOST=postgres
POSTGRES_PORT=5432
POSTGRES_DB=shorgan_rentals
POSTGRES_USER=shorgan
POSTGRES_PASSWORD=<secure-password>

# JWT
JWT_SECRET=<random-256-bit-secret>
JWT_EXPIRATION=86400000

# Redis
REDIS_HOST=redis
REDIS_PORT=6379

# MinIO (File Storage)
MINIO_ENDPOINT=http://minio:9000
MINIO_ACCESS_KEY=<access-key>
MINIO_SECRET_KEY=<secret-key>

# Email (SMTP)
MAIL_HOST=smtp.example.com
MAIL_PORT=587
MAIL_USERNAME=<email-username>
MAIL_PASSWORD=<email-password>
MAIL_FROM=noreply@shorgan.com

# Stripe
STRIPE_API_KEY=sk_test_xxx
STRIPE_WEBHOOK_SECRET=whsec_xxx

# Application
APP_URL=http://localhost
APP_NAME=Shorgan Rentals
```

#### Frontend Configuration
```env
VITE_API_URL=http://localhost:8080/api
VITE_STRIPE_PUBLIC_KEY=pk_test_xxx
```

## Deployment

### Production Deployment

1. **Update environment variables** for production
2. **Configure SSL certificates** (Let's Encrypt recommended)
3. **Set up backups** for PostgreSQL and MinIO
4. **Configure firewall** rules
5. **Enable monitoring** and logging

```bash
# Production deployment
docker-compose -f docker-compose.prod.yml up -d
```

### Backup and Restore

#### Backup Database
```bash
docker-compose exec postgres pg_dump -U shorgan shorgan_rentals > backup.sql
```

#### Restore Database
```bash
docker-compose exec -T postgres psql -U shorgan shorgan_rentals < backup.sql
```

#### Backup Files
```bash
docker-compose exec minio mc mirror local/shorgan-rentals /backup/files
```

## Project Structure

```
shorgan-rentals/
├── backend/                    # Spring Boot backend
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/shorgan/rentals/
│   │   │   │   ├── config/           # Configuration classes
│   │   │   │   ├── controller/       # REST controllers
│   │   │   │   ├── dto/              # Data transfer objects
│   │   │   │   ├── entity/           # JPA entities
│   │   │   │   ├── repository/       # Data repositories
│   │   │   │   ├── service/          # Business logic
│   │   │   │   ├── security/         # Security configuration
│   │   │   │   └── util/             # Utility classes
│   │   │   └── resources/
│   │   │       ├── application.yml   # Application config
│   │   │       └── db/migration/     # Flyway migrations
│   │   └── test/                     # Unit and integration tests
│   ├── Dockerfile
│   └── pom.xml
├── frontend/                   # Vue.js frontend
│   ├── src/
│   │   ├── assets/                   # Static assets
│   │   ├── components/               # Vue components
│   │   ├── views/                    # Page components
│   │   ├── router/                   # Vue Router config
│   │   ├── store/                    # Pinia stores
│   │   ├── services/                 # API services
│   │   ├── utils/                    # Utility functions
│   │   ├── App.vue
│   │   └── main.ts
│   ├── public/
│   ├── Dockerfile
│   ├── package.json
│   └── vite.config.ts
├── nginx/                      # Nginx configuration
│   ├── nginx.conf
│   └── Dockerfile
├── docker-compose.yml          # Development compose
├── docker-compose.prod.yml     # Production compose
├── .env.example                # Environment template
└── README.md
```

## API Documentation

API documentation is available via Swagger UI when running the backend:
- Development: http://localhost:8080/swagger-ui.html
- Production: https://yourdomain.com/api/swagger-ui.html

## Testing

### Backend Tests
```bash
cd backend
./mvnw test
```

### Frontend Tests
```bash
cd frontend
npm run test
```

### Integration Tests
```bash
docker-compose -f docker-compose.test.yml up --abort-on-container-exit
```

## Monitoring and Logging

- **Application Logs**: Available via `docker-compose logs`
- **Access Logs**: Nginx access and error logs
- **Audit Logs**: Stored in database, accessible via admin panel
- **Metrics**: Integration ready for Prometheus/Grafana

## Troubleshooting

### Common Issues

**Port already in use**
```bash
# Check what's using the port
sudo lsof -i :80
# Stop the service or change port in docker-compose.yml
```

**Database connection failed**
```bash
# Check if PostgreSQL is running
docker-compose ps postgres
# View logs
docker-compose logs postgres
```

**File upload fails**
```bash
# Check MinIO is running
docker-compose ps minio
# Verify MinIO credentials in .env
```

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## License

This project is proprietary software for Shorgan Rentals.

## Support

For issues, questions, or support, please contact: support@shorgan.com

## Roadmap

### Phase 1 (Current)
- ✅ Core property management
- ✅ Application system
- ✅ Payment processing
- ✅ Document management
- ✅ Messaging system

### Phase 2 (Future)
- [ ] Mobile applications (iOS/Android)
- [ ] Maintenance request tracking
- [ ] Automated rent reminders
- [ ] Advanced reporting and analytics
- [ ] Multi-language support
- [ ] Integration with third-party background check services
- [ ] E-signature integration (DocuSign/HelloSign)
- [ ] Automated lease renewals
- [ ] Accounting software integration (QuickBooks)

## Acknowledgments

Built with:
- Spring Boot
- Vue.js
- PostgreSQL
- Tailwind CSS
- Stripe
- And many other open-source projects
