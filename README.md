# SolidGate Payment Automation Test Suite

This project is an automated test suite for a payment processing system, combining UI and API testing to ensure end-to-end payment flow functionality.

## Project Structure

The project follows a typical Gradle structure with the following key components:

- **UI Layer**: Selenium WebDriver with Selenide framework for browser automation
- **API Layer**: REST Assured for REST API testing  
- **Configuration**: Owner framework for managing application properties
- **Data Generation**: JavaFaker for creating realistic test data
- **Utilities**: Lombok for reducing boilerplate code and helper utilities
- **Reporting**: Allure for rich HTML test reports with request/response details and failure screenshots

## Technologies and Tools

### Core Dependencies
- **Java 11+** - Programming language
- **Gradle** - Build automation and dependency management
- **JUnit 5** - Testing framework
- **Selenium WebDriver** (via Selenide) - Browser automation
- **REST Assured** - REST API testing
- **AssertJ** - Fluent assertion library
- **Owner** - Configuration management
- **JavaFaker** - Test data generation
- **Lombok** - Reduce boilerplate code
- **Guava** - Google core libraries
- **Allure** - Test reporting framework

## Local Setup

### Prerequisites
1. **Java JDK 11 or higher** installed
2. **Gradle** installed (or use the provided `gradlew` script)
3. **Chrome Browser** installed (as configured by default)

### Setting Up Secrets for Local Run

#### For Command Line Execution
Set the environment variables in your terminal session:
```bash
export PUBLIC_KEY=`your_public_key_here`
export SECRET_KEY=`your_secret_key_here`
```

#### For IntelliJ IDEA Run Configuration
1. Open the **Run/Debug Configurations** dialog (Run → Edit Configurations...)
2. Select your test configuration or create a new one
3. In the **Environment Variables** section:
   - Click the folder icon with the green plus sign
   - Add the following environment variables:
     - `PUBLIC_KEY` = `your_public_key_here`
     - `SECRET_KEY` = `your_secret_key_here`
4. Apply the changes and run your tests

### Installation Steps

1. Clone the repository:
```bash
git clone <repository-url>
```

2. Navigate to the project directory:
```bash
cd solidgate-task
```

3. Ensure all dependencies are downloaded:
```bash
./gradlew build
```

## Running Tests

### Using Gradle (Recommended)

#### Run All Tests
```bash
./gradlew test
```

## Allure Reporting

Test results are collected automatically into `build/allure-results` after each run. The report includes:
- Step-by-step test execution timeline
- Full HTTP request and response details for every API call
- Screenshots attached automatically on UI test failure

### Prerequisites

Install the Allure CLI via Homebrew (macOS):
```bash
brew install allure
```

Or via Scoop (Windows):
```bash
scoop install allure
```

### Generate and Open the Report

Run tests and immediately open an interactive report in the browser:
```bash
./gradlew test && allure serve build/allure-results
```

To generate a static HTML report without opening the browser:
```bash
allure generate build/allure-results -o build/allure-report --clean
```

Then open `build/allure-report/index.html` in any browser.

### Using IDE

The project can also be imported into IDEs like IntelliJ IDEA or Eclipse. Make sure to:
1. Import as Gradle project
2. Configure JDK 11 or higher
3. Enable annotation processing for Lombok

## Configuration

Configuration is managed through multiple sources:

### Main Configuration Properties
Configuration is managed through `src/main/resources/configuration.properties` file:

```properties
# API Base URLs
payment.page.base.url=https://payment-page.solidgate.com
card.payment.base.url=https://pay.solidgate.com

# UI Configuration
browser=chrome
browser.size=1920x1080
timeout=10000
```

### Secret Configuration
Sensitive configuration such as API keys are managed through the `SecretConfiguration` interface, which reads from system environment variables:

```java
@Config.Sources({
    "system:env",
})
public interface SecretConfiguration extends Config {

    @Key("PUBLIC_KEY")
    String publicKey();

    @Key("SECRET_KEY")
    String secretKey();
}
```

These secrets should be set in your environment:
- `PUBLIC_KEY` - Your application's public key
- `SECRET_KEY` - Your application's secret key

The configuration is loaded automatically at runtime through the `ConfigurationProvider` class.

## License

This project is licensed under the MIT License - see the LICENSE file for details.