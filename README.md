# ChiefAI

ChiefAI is a Java-based application designed to automate and manage tasks using AI-driven services. It includes features for reading emails, scheduling tasks, integrating with Gemini and Jira services, and more.

## Features
- Email reading and processing
- Task scheduling
- Integration with Gemini AI service
- Integration with Jira for task management
- Modular service-oriented architecture

## Project Structure
```
src/
  main/
    java/
      com/proximus/chiefai/
        ChiefaiApplication.java         # Main Spring Boot application
        model/                         # Data models (Task, TaskResult)
        scheduler/                     # Scheduling logic (EmailScheduler)
        service/                       # Service layer (ChiefAIService, EmailReaderService, GeminiService, JiraService)
    resources/
      application.properties           # Application configuration
      static/                          # Static resources
      templates/                       # Templates (if any)
  test/
    java/com/proximus/chiefai/         # Unit and integration tests
```

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6+

### Build and Run
1. Clone the repository:
   ```
   git clone <repository-url>
   cd chiefai
   ```
2. Build the project:
   ```
   ./mvnw clean install
   ```
3. Run the application:
   ```
   ./mvnw spring-boot:run
   ```

### Configuration
Edit `src/main/resources/application.properties` to set up email, Gemini, Jira, and other service credentials.

## Testing
Run tests with:
```
./mvnw test
```

## Contributing
Pull requests are welcome. For major changes, please open an issue first to discuss what you would like to change.

## License
This project is licensed under the MIT License.

