# Calculator - Java Desktop Application

A comprehensive desktop calculator application built in Java with a modern GUI inspired by the Apple Calculator design. This project demonstrates object-oriented programming principles, GUI development with Swing, and includes both basic arithmetic and scientific functions.

## Features

### Basic Operations
- Addition (+)
- Subtraction (-)
- Multiplication (×)
- Division (÷)
- Equals (=)
- Clear (C)

### Scientific Functions
- Square (x²)
- Square Root (√x)
- Reciprocal (1/x)
- Trigonometric functions: sin, cos, tan
- Inverse trigonometric functions: sin⁻¹, cos⁻¹, tan⁻¹
- Sign change (±)

### User Interface
- Modern, Apple Calculator-inspired design
- Right-to-left text orientation for natural number display
- Responsive button layout with GridBagLayout
- Keyboard support for number input
- Error handling for division by zero and invalid operations

## Project Structure

```
src/main/java/com/calculator/
├── CalculatorMain.java          # Application entry point
├── Calculator.java              # Core calculation logic and enums
├── CalculatorUI.java            # GUI implementation and event handling
├── CalculatorButton.java        # Custom button component
├── CommonFunctions.java         # Utility functions for button creation
├── PrimitiveOperators.java      # Basic arithmetic operations
└── TrigonometricOperators.java  # Scientific/trigonometric operations
```

## Building and Running

### Prerequisites
- Java 11 or higher
- Gradle 7.3 or higher

### Build Commands

```bash
# Compile the project
./gradlew build

# Run the application
./gradlew run

# Create executable JAR
./gradlew jar

# Create native-like executable with custom runtime
./gradlew createNativeExecutable
```

### Running the Application

#### Option 1: Using Gradle
```bash
./gradlew run
```

#### Option 2: Using the JAR file
```bash
java -jar build/libs/calculator-1.0.jar
```

#### Option 3: Using the native executable (Windows)
```bash
# Navigate to build/distributions/Calculator/
Calculator.bat
```

#### Option 4: Using the native executable (Linux/Mac)
```bash
# Navigate to build/distributions/Calculator/
./Calculator.sh
```

## Testing

The project includes comprehensive unit tests using JUnit 5:

```bash
# Run all tests
./gradlew test

# Run tests with coverage report
./gradlew test jacocoTestReport
```

Test reports are generated in `build/reports/tests/test/`

## Architecture

### Design Patterns
- **Strategy Pattern**: Different operation types (two-operator vs single-operator)
- **Command Pattern**: Button actions mapped to calculator operations
- **Observer Pattern**: Event-driven GUI updates

### Key Classes

#### Calculator.java
- Core calculation engine
- Enumerates operation types (`twoOperator`, `singleOperator`)
- Handles both basic arithmetic and scientific functions
- Manages calculation state and number storage

#### CalculatorUI.java
- Main GUI controller
- Implements ActionListener for button events
- Manages layout using GridBagLayout
- Handles keyboard input and display updates

#### CalculatorButton.java
- Custom button component
- Provides consistent styling and behavior
- Supports different button types and configurations

## Special Notes

- **Single Operator Behavior**: Pressing a single operator button (like square root) immediately displays the result without requiring "="
- **Input Handling**: After pressing an operand, the first button press immediately after may not register (known UI quirk)
- **Button Layout**: Uses array-based button generation which limits positioning flexibility but ensures consistency

## Dependencies

- **Java Desktop**: AWT and Swing for GUI components
- **JUnit 5**: For unit testing
- **Google Guava**: Utility library for enhanced functionality

## Distribution

The project creates multiple distribution formats:

1. **Standard JAR**: `build/libs/calculator-1.0.jar`
2. **Native Executable**: `build/distributions/Calculator/` (includes custom Java runtime)
3. **Archive Formats**: `build/distributions/app.tar` and `app.zip`

The native executable is self-contained (~50MB) and includes a complete Java runtime, making it runnable on systems without Java installed.


## License

This project is developed for educational purposes as part of CS 3354 coursework.

## Version

Current Version: 1.0

---

*For technical support or questions about this calculator implementation, please refer to the source code documentation and unit tests.*
