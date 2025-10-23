# Lab Assignment 11: JUnit and Mockito Testing

This project implements two Java components with comprehensive unit testing using JUnit and Mockito frameworks.

## Project Structure

```
ArrayFlattenerProject/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── lab/
    │               ├── ArrayFlattener.java
    │               ├── ArrayFlattenerService.java
    │               └── ArrayReversor.java
    └── test/
        └── java/
            └── com/
                └── lab/
                    ├── ArrayFlattenerTest.java
                    ├── ArrayFlattenerTestSuite.java
                    ├── ArrayReversorTest.java
                    └── ArrayReversorTestCases.java
```

## Part 1: ArrayFlattener Component

### Description
The `ArrayFlattener` class provides functionality to flatten a 2-D nested array into a 1-D array.

### Method Signature
```java
public int[] flattenArray(int[][] nestedArray)
```

### Example
- **Input:** `[[1,3], [0], [4,5,9]]`
- **Output:** `[1, 3, 0, 4, 5, 9]`

### Unit Tests
The `ArrayFlattenerTest` class includes two test cases:
1. **testFlattenArray_ValidInput**: Tests with a valid 2-D nested array
2. **testFlattenArray_NullInput**: Tests with null input (expects `IllegalArgumentException`)

### Test Suite
`ArrayFlattenerTestSuite` - Contains all ArrayFlattener test cases

## Part 2: ArrayReversor Component

### Description
The `ArrayReversor` class provides functionality to flatten and reverse a 2-D nested array. It uses dependency injection to utilize the `ArrayFlattenerService` for flattening operations.

### Method Signature
```java
public int[] reverseArray(int[][] nestedArray)
```

### Example
- **Input:** `[[1,3], [0], [4,5,9]]`
- **Output:** `[9, 5, 4, 0, 3, 1]`

### Dependency
- **ArrayFlattenerService**: A remote/unavailable service that is mocked in tests using Mockito

### Unit Tests with Mockito
The `ArrayReversorTest` class includes:
1. **testReverseArray_ValidInput**: Tests with a valid 2-D nested array
2. **testReverseArray_NullInput**: Tests with null input (expects `IllegalArgumentException`)
3. **Additional test**: Tests with empty array

All tests include verification that the `ArrayFlattenerService` was properly invoked using Mockito's `verify()` method.

### Test Suite
`ArrayReversorTestCases` - Contains all ArrayReversor test cases

## Technologies Used

- **Java 8+**
- **Maven** - Build and dependency management
- **JUnit 4.13.2** - Unit testing framework
- **Mockito 4.11.0** - Mocking framework

## Building the Project

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Apache Maven 3.6 or higher

### Compile the Project
```bash
mvn clean compile
```

### Run Tests
```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=ArrayFlattenerTest
mvn test -Dtest=ArrayReversorTest

# Run test suites
mvn test -Dtest=ArrayFlattenerTestSuite
mvn test -Dtest=ArrayReversorTestCases
```

### Build JAR
```bash
mvn clean package
```

## Running the Command-Line Applications

### ArrayFlattener
```bash
java -cp target/array-flattener-project-1.0-SNAPSHOT.jar com.lab.ArrayFlattener
```

### ArrayReversor
```bash
java -cp target/array-flattener-project-1.0-SNAPSHOT.jar com.lab.ArrayReversor
```

## Key Concepts Demonstrated

### JUnit Testing
- **@Test** annotation for test methods
- **@Before** annotation for setup methods
- **assertEquals/assertArrayEquals** for assertions
- **@Test(expected = Exception.class)** for exception testing
- **Test Suites** using @RunWith and @SuiteClasses

### Mockito Mocking
- **@Mock** annotation for creating mock objects
- **@RunWith(MockitoJUnitRunner.class)** for Mockito integration
- **when().thenReturn()** for stubbing method behavior
- **verify()** for verifying method invocations
- **times()** for specifying invocation count
- **never()** for verifying methods were not called

### Best Practices
1. **Dependency Injection**: ArrayReversor uses constructor injection for testability
2. **Interface-based Design**: ArrayFlattenerService is an interface, making it easy to mock
3. **Verification**: All tests verify that mocked services were properly invoked
4. **Separation of Concerns**: Each component has a single responsibility
5. **Proper Exception Handling**: Input validation with meaningful exceptions

## Test Coverage Summary

### ArrayFlattener
- ✅ Valid 2-D array input
- ✅ Null input handling

### ArrayReversor
- ✅ Valid 2-D array input
- ✅ Null input handling
- ✅ Service invocation verification
- ✅ Empty array handling

## Example Test Output

```
✓ Verified: ArrayFlattenerService.flattenArray() was invoked exactly once
✓ Verified: ArrayFlattenerService.flattenArray() was not invoked for null input
```

## Notes

- The `ArrayFlattenerService` is designed as a remote service interface that would be unavailable in production, hence the use of mocking in tests
- The actual implementation of ArrayFlattenerService is only provided in the main() method for demonstration purposes
- All tests use Mockito to ensure that the service dependency is properly utilized and not bypassed

## Author
Lab Assignment 11 - Unit Testing with JUnit and Mockito

## License
Educational Use
