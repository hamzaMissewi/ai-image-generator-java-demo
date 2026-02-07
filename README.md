# AI Chatbot & Image Generator

A Spring Boot application that provides AI-powered chat and image generation capabilities using Spring AI framework.

## Features

- 💬 **AI Chat Interface**: Interactive chat with AI models
- 🎨 **Image Generation**: Generate images from text descriptions
- 🔒 **Security**: Configured with Spring Security
- 🌐 **REST API**: RESTful endpoints for integration
- 📱 **Responsive UI**: Modern web interface with real-time interaction

## Tech Stack

- **Backend**: Spring Boot 3.5.11-SNAPSHOT
- **AI Framework**: Spring AI 1.1.2
- **AI Providers**: 
  - Google Gemini (GenAI)
  - Mistral AI
  - OpenAI (configurable)
- **Database**: MySQL (optional)
- **Security**: Spring Security
- **Frontend**: HTML5, CSS3, JavaScript
- **Build Tool**: Gradle

## Quick Start

### Prerequisites

- Java 25 or higher
- Gradle 7.0 or higher

### Running the Application

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd chatbot-ai-image-generator
   ```

2. **Configure AI Services (Optional)**
   
   Edit `src/main/resources/application.properties` to add your API keys:
   
   ```properties
   # For OpenAI
   spring.ai.openai.api-key=your_openai_api_key
   
   # For Google Gemini
   spring.ai.google.genai.api-key=your_google_api_key
   
   # For Mistral AI
   spring.ai.mistralai.api-key=your_mistral_api_key
   ```

   **Note**: The application will work in demo mode without API keys, using mock responses.

3. **Run the application**
   ```bash
   ./gradlew bootRun
   ```
   
   Or on Windows:
   ```bash
   gradlew.bat bootRun
   ```

4. **Access the application**
   
   Open your browser and navigate to: `http://localhost:8080`

## API Endpoints

### Chat API
- **POST** `/api/chat` - Send a message to the AI chatbot
   
   ```json
   {
     "message": "Hello, how are you?"
   }
   ```

### Image Generation API
- **POST** `/api/image` - Generate an image from text
   
   ```json
   {
     "prompt": "A beautiful sunset over mountains"
   }
   ```

### Health Check
- **GET** `/api/health` - Check application status

## Configuration

### Database Configuration (Optional)

The application can be configured to use MySQL for data persistence:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/chatbot_db
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### AI Service Configuration

Choose from the following AI providers:

1. **OpenAI** (Recommended for chat)
2. **Google Gemini** (Good for both chat and image)
3. **Mistral AI** (Alternative chat provider)

## Project Structure

```
src/
├── main/
│   ├── java/com/hamza/chatbot_ai_image_generator/
│   │   ├── ChatbotAiImageGeneratorApplication.java
│   │   ├── controller/
│   │   │   └── ChatController.java
│   │   ├── service/
│   │   │   ├── ChatService.java
│   │   │   └── ImageService.java
│   │   └── config/
│   │       ├── SecurityConfig.java
│   │       └── AiConfig.java
│   └── resources/
│       ├── application.properties
│       └── static/
│           └── index.html
└── test/
    └── java/com/hamza/chatbot_ai_image_generator/
        └── ChatbotAiImageGeneratorApplicationTests.java
```

## Development

### Building the Project

```bash
./gradlew build
```

### Running Tests

```bash
./gradlew test
```

### Creating Executable JAR

```bash
./gradlew bootJar
```

## Deployment

### Docker Deployment

1. **Build the JAR**
   ```bash
   ./gradlew bootJar
   ```

2. **Create Dockerfile**
   ```dockerfile
   FROM openjdk:25-jre-slim
   COPY build/libs/*.jar app.jar
   EXPOSE 8080
   ENTRYPOINT ["java", "-jar", "/app.jar"]
   ```

3. **Build and Run Docker Image**
   ```bash
   docker build -t chatbot-ai-generator .
   docker run -p 8080:8080 chatbot-ai-generator
   ```

### Environment Variables

You can use environment variables instead of properties:

```bash
export SPRING_AI_OPENAI_API_KEY=your_key
export SPRING_AI_GOOGLE_GENAI_API_KEY=your_key
export SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/chatbot_db
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## License

This project is licensed under the MIT License.

## Support

For issues and questions:
- Create an issue in the GitHub repository
- Check the [Spring AI Documentation](https://docs.spring.io/spring-ai/)
- Review the [Spring Boot Documentation](https://docs.spring.io/spring-boot/)

## Demo Mode

Without API keys configured, the application runs in demo mode:
- Chat responses are simulated
- Image generation uses placeholder images from Picsum
- All features remain functional for testing purposes
