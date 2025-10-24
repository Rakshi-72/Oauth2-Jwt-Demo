# OAuth2 JWT Demo Application

This is a Spring Boot application demonstrating OAuth2 authentication with Azure AD and JWT token handling.

## Prerequisites

- Java 17 or higher
- Maven 3.6.x or higher
- An Azure account with an Active Directory tenant
- SSL certificates (included in the project: `cert.pem` and `key.pem`)

## Environment Setup

1. Create a `.env` file in the root directory of the project with the following variables:

```env
AZURE_CLIENT_ID=your_azure_client_id
AZURE_CLIENT_SECRET=your_azure_client_secret
AZURE_TENANT_ID=your_azure_tenant_id
JWT_SECRET=your_jwt_secret_key
JWT_EXPIRATION_MS=86400000
JWT_COOKIE_NAME=auth_token
```

Replace the placeholder values with your actual Azure AD application credentials.

## SSL Certificates

The application uses SSL for secure communication. The certificates are already included in the project:

- `cert.pem`: SSL certificate
- `key.pem`: Private key

These files should be located in:

- Project root directory
- `src/main/resources/` directory

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/rakshi/outh2/
│   │       ├── controllers/
│   │       ├── exceptio/
│   │       └── security/
│   │           ├── config/
│   │           ├── filter/
│   │           └── service/
│   └── resources/
│       ├── application.yml
│       ├── cert.pem
│       └── key.pem
```

## Building the Application

To build the application, run:

```bash
mvn clean install
```

## Running the Application

There are two ways to run the application:

1. Using Maven:

```bash
mvn spring-boot:run
```

2. Using the JAR file:

```bash
java -jar target/OAuth2-Jwt-Demo-0.0.1-SNAPSHOT.jar
```

The application will automatically load the environment variables from your `.env` file when it starts.

## Configuration

The main configuration is in `application.yml`:

- OAuth2 configuration with Azure AD
- JWT settings
- SSL configuration

## Security Features

1. OAuth2 Authentication with Azure AD
2. JWT Token Generation and Validation
3. Secure Cookie Handling
4. SSL/HTTPS Support

## Important Notes

1. Keep your `.env` file secure and never commit it to version control
2. The SSL certificates included are for development purposes only
3. Update the JWT secret in production with a strong, unique value
4. The default JWT token expiration is set to 24 hours (86400000 milliseconds)

## Error Handling

The application includes a global exception handler (`GeneralExceptionHandler.java`) for managing various types of errors that might occur during authentication and authorization.

## Endpoints

- `/oauth2/authorization/azure`: Initiates the OAuth2 login flow with Azure AD
- `/login/oauth2/code/azure`: OAuth2 callback URL
- Any other endpoints will require authentication

## Development

For development purposes, you can:

1. Modify the OAuth2 configuration in `application.yml`
2. Adjust JWT settings in the `.env` file
3. Update security configurations in `SecurityConfig.java`

## Production Considerations

Before deploying to production:

1. Use proper SSL certificates
2. Update the JWT secret
3. Configure appropriate CORS settings
4. Review and adjust security headers
5. Set up proper logging
6. Configure rate limiting if needed
