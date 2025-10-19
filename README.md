# Project Report Generator

A Spring Boot application with Thymeleaf and Bootstrap for collecting project data and generating comprehensive reports with interactive charts and email functionality.

## Features

- **Data Collection Form**: Collect project information including:
  - Project name and multiple release dates
  - Key features delivered
  - Support tasks and risk issues
  - Development metrics (dev stories, bugs)
  - Bug categories (code, environment config, design, integration)
  - Testing metrics (automated/manual scenarios, regression/smoke tests)

- **Interactive Reports**: Generate visual reports with:
  - Project timeline with release dates
  - Bar charts for dev stories vs bugs
  - Pie charts for bug category distribution
  - Bar charts for regression vs smoke tests
  - Comprehensive project statistics

- **Email Functionality**: Send HTML reports via email to specified recipients

- **CRUD Operations**: Full project management with create, read, update, and delete functionality

## Technology Stack

- **Backend**: Spring Boot 3.2.0, Spring Data JPA, Spring Mail
- **Frontend**: Thymeleaf, Bootstrap 5.3.0, Chart.js
- **Database**: H2 (in-memory database)
- **Java**: JDK 17+

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## Installation & Setup

1. **Clone or download the project files**

2. **Configure Email Settings** (Optional - for email functionality):
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.mail.host=smtp.gmail.com
   spring.mail.port=587
   spring.mail.username=your-email@gmail.com
   spring.mail.password=your-app-password
   ```

3. **Run the Application**:
   ```bash
   mvn spring-boot:run
   ```

4. **Access the Application**:
   - Main application: http://localhost:8080
   - H2 Database Console: http://localhost:8080/h2-console
     - JDBC URL: `jdbc:h2:mem:testdb`
     - Username: `sa`
     - Password: `password`

## Usage

### 1. Adding a New Project
- Navigate to the home page (http://localhost:8080)
- Fill in the project information form
- Add multiple release dates using the "Add Release Date" button
- Click "Save Project"

### 2. Managing Projects
- View all projects at http://localhost:8080/projects
- Click on any project to view detailed information
- Edit projects using the "Edit" button
- Delete projects using the "Delete" button

### 3. Generating Reports
- Navigate to http://localhost:8080/report
- View interactive charts and project statistics
- Send reports via email by entering an email address

### 4. Email Reports
- On the report page, enter an email address
- Click "Send Report" to email the HTML report
- The report will be sent as an HTML email with all project data and charts

## Project Structure

```
src/
├── main/
│   ├── java/com/example/projectreportgenerator/
│   │   ├── ProjectReportGeneratorApplication.java
│   │   ├── controller/
│   │   │   └── ProjectController.java
│   │   ├── entity/
│   │   │   └── Project.java
│   │   ├── repository/
│   │   │   └── ProjectRepository.java
│   │   └── service/
│   │       ├── ProjectService.java
│   │       └── EmailService.java
│   └── resources/
│       ├── application.properties
│       └── templates/
│           ├── index.html
│           ├── projects.html
│           ├── project-detail.html
│           ├── edit-project.html
│           └── report.html
└── pom.xml
```

## Data Model

The `Project` entity includes:
- Basic information (name, release dates)
- Features and tasks (key features, support tasks, risk issues)
- Development metrics (dev stories, total bugs)
- Bug categories (code, environment config, design, integration)
- Testing metrics (automated/manual scenarios, newly added, regression, smoke)

## Features in Detail

### Interactive Charts
- **Dev Stories vs Bugs Bar Chart**: Visual comparison of development stories and bug counts
- **Bug Category Pie Chart**: Distribution of bugs across different categories
- **Regression vs Smoke Tests Bar Chart**: Testing metrics visualization

### Email Reports
- HTML-formatted reports with embedded styling
- Comprehensive project data presentation
- Professional layout matching the web interface

### Responsive Design
- Bootstrap 5.3.0 for responsive layout
- Mobile-friendly interface
- Modern UI with Font Awesome icons

## Configuration

### Database Configuration
The application uses H2 in-memory database by default. To use a different database:

1. Add the appropriate database dependency to `pom.xml`
2. Update `application.properties` with database connection details
3. Update JPA configuration if needed

### Email Configuration
For email functionality, configure SMTP settings in `application.properties`:

```properties
spring.mail.host=your-smtp-host
spring.mail.port=587
spring.mail.username=your-email
spring.mail.password=your-password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

## Troubleshooting

### Common Issues

1. **Port Already in Use**: Change the port in `application.properties`:
   ```properties
   server.port=8081
   ```

2. **Email Not Sending**: Verify SMTP settings and ensure proper authentication

3. **Database Issues**: Check H2 console access and connection settings

### Development Tips

- The application uses H2 in-memory database, so data is lost on restart
- For persistent data, configure a file-based H2 database or external database
- Enable debug logging by adding `logging.level.com.example=DEBUG` to `application.properties`

## License

This project is open source and available under the MIT License.

## Support

For issues or questions, please check the application logs or contact the development team.