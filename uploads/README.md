# Java File System - Spring Boot Application

A Maven-based Spring Boot application that provides REST API endpoints for file system operations.

## Features

- **File System Operations**: List files, get file information, create directories
- **Database Integration**: H2 in-memory database with JPA/Hibernate
- **REST API**: RESTful endpoints for file operations
- **File Metadata Storage**: Store file information in database
- **Search Capabilities**: Search files by name, size, and other criteria

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database** (in-memory)
- **Maven**

## Project Structure

```
javafilesystem/
├── src/
│   ├── main/
│   │   ├── java/com/example/javafilesystem/
│   │   │   ├── JavaFileSystemApplication.java
│   │   │   ├── controller/
│   │   │   │   └── FileController.java
│   │   │   ├── entity/
│   │   │   │   └── FileEntity.java
│   │   │   ├── repository/
│   │   │   │   └── FileRepository.java
│   │   │   └── service/
│   │   │       └── FileService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/example/javafilesystem/
│           └── JavaFileSystemApplicationTests.java
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Running the Application

1. **Clone or navigate to the project directory**
   ```bash
   cd javafilesystem
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - Application: http://localhost:8080
   - H2 Console: http://localhost:8080/h2-console
     - JDBC URL: `jdbc:h2:mem:testdb`
     - Username: `sa`
     - Password: `password`

## API Endpoints

### File Operations

- **GET** `/api/files/list?path={directory_path}` - List files in a directory
- **GET** `/api/files/info?path={file_path}` - Get file information
- **POST** `/api/files/create-directory?path={directory_path}` - Create a new directory
- **POST** `/api/files/upload` - Upload a single file
  - Parameters:
    - `file` (MultipartFile): The file to upload
    - `destination` (String, optional): Destination directory (default: current directory)

### Database Operations (via FileService)

The application includes a service layer for database operations:
- Save file metadata to database
- Search files by name
- Get files by size range
- Scan directories and store file information

## Configuration

The application is configured via `application.properties`:

- **Server Port**: 8080
- **Database**: H2 in-memory database
- **JPA**: Hibernate with auto table creation
- **File Upload**: 10MB max file size

## Development

### Adding New Features

1. **Controllers**: Add REST endpoints in the `controller` package
2. **Services**: Add business logic in the `service` package
3. **Entities**: Add JPA entities in the `entity` package
4. **Repositories**: Add data access in the `repository` package

### Testing

Run tests with:
```bash
mvn test
```

## Security Notes

⚠️ **Important**: This application is designed for development and demonstration purposes. For production use:

- Implement proper authentication and authorization
- Add input validation and sanitization
- Configure proper database security
- Implement file access controls
- Add logging and monitoring

## License

This project is for educational and demonstration purposes. 