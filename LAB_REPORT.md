# Lab Assignment 11 - Implementation Report
## Code Implementation and Testing using JUnit and Mockito frameworks

**Student Name:** [Your Name]  
**Date:** October 23, 2025  
**Course:** Software Testing  

---

## Executive Summary

This lab assignment demonstrates proficiency in:
- Implementing unit tests using the JUnit framework
- Creating mock objects using the Mockito framework
- Testing components with external dependencies
- Creating comprehensive test suites
- Implementing proper dependency injection for testability

---

## Part 1: ArrayFlattener Component

### 1.1 Implementation Details

The `ArrayFlattener` class implements a simple yet effective algorithm to flatten 2-D nested arrays:

**Algorithm:**
1. Validate input (throw exception if null)
2. Calculate total size needed by iterating through all sub-arrays
3. Create a flattened array of the calculated size
4. Populate the flattened array by iterating through all elements
5. Return the flattened array

**Key Features:**
- Handles null sub-arrays gracefully
- O(n) time complexity where n is total number of elements
- O(n) space complexity for the output array
- Proper input validation with meaningful exceptions

### 1.2 Unit Tests Implementation

**Test Case (a): Valid Input**
```java
@Test
public void testFlattenArray_ValidInput()
```
- Tests the happy path with input: `[[1,3], [0], [4,5,9]]`
- Expected output: `[1, 3, 0, 4, 5, 9]`
- Uses `assertArrayEquals` to verify element-by-element equality
- Uses `assertEquals` to verify array length

**Test Case (b): Null Input**
```java
@Test(expected = IllegalArgumentException.class)
public void testFlattenArray_NullInput()
```
- Tests error handling when input is null
- Expects `IllegalArgumentException` to be thrown
- Demonstrates proper exception testing in JUnit

### 1.3 Test Suite

The `ArrayFlattenerTestSuite` class groups all ArrayFlattener tests:
- Uses `@RunWith(Suite.class)` annotation
- Uses `@SuiteClasses` to specify test classes
- Allows running all related tests together

---

## Part 2: ArrayReversor Component with Mockito

### 2.1 Implementation Details

The `ArrayReversor` class demonstrates:

**Dependency Injection Pattern:**
```java
public ArrayReversor(ArrayFlattenerService flattenerService) {
    this.flattenerService = flattenerService;
}
```
- Constructor injection for loose coupling
- Makes the class easily testable with mocks
- Follows SOLID principles (Dependency Inversion)

**Algorithm:**
1. Validate input (throw exception if null)
2. Use `ArrayFlattenerService` to flatten the array
3. Create a new array and populate it in reverse order
4. Return the reversed array

### 2.2 Mocking Strategy

**Why Mock?**
- `ArrayFlattenerService` is a remote/unavailable service
- Cannot rely on external dependencies in unit tests
- Need to isolate the component under test
- Want to verify that the service is being called correctly

**Mockito Implementation:**
```java
@Mock
private ArrayFlattenerService mockFlattenerService;

@RunWith(MockitoJUnitRunner.class)
public class ArrayReversorTest
```

### 2.3 Unit Tests with Verification

**Test Case (a): Valid Input with Mock**
```java
@Test
public void testReverseArray_ValidInput()
```

**Key Components:**
1. **Arrange:** Setup mock behavior
   ```java
   when(mockFlattenerService.flattenArray(input)).thenReturn(flattenedArray);
   ```

2. **Act:** Execute the method under test
   ```java
   int[] result = reversor.reverseArray(input);
   ```

3. **Assert:** Verify the output
   ```java
   assertArrayEquals("Reversed array should match expected output", expected, result);
   ```

4. **Verify:** Confirm service invocation
   ```java
   verify(mockFlattenerService, times(1)).flattenArray(input);
   ```

**Test Case (b): Null Input with Verification**
```java
@Test(expected = IllegalArgumentException.class)
public void testReverseArray_NullInput()
```

**Critical Verification:**
- Uses `verify(mockFlattenerService, never()).flattenArray(any())`
- Ensures the service is NOT called when input is invalid
- Proves that input validation happens before service invocation
- Demonstrates that we're not bypassing the dependency

### 2.4 Additional Test Coverage

An extra test for edge cases:
```java
@Test
public void testReverseArray_EmptyArray()
```
- Tests behavior with empty input `{}`
- Verifies service is still invoked
- Ensures consistency in service usage

### 2.5 Test Suite

The `ArrayReversorTestCases` suite:
- Groups all ArrayReversor tests
- Can be run independently
- Provides comprehensive test coverage report

---

## Testing Framework Analysis

### JUnit Features Utilized

1. **Annotations:**
   - `@Test` - Marks test methods
   - `@Before` - Setup method executed before each test
   - `@RunWith` - Specifies custom test runner
   - `@SuiteClasses` - Defines test suite composition

2. **Assertions:**
   - `assertEquals()` - Verifies equality
   - `assertArrayEquals()` - Verifies array equality element-by-element
   - Exception testing with `expected` parameter

3. **Test Organization:**
   - Separate test classes for each component
   - Test suites for logical grouping
   - Clear naming conventions

### Mockito Features Utilized

1. **Mock Creation:**
   - `@Mock` annotation for automatic mock creation
   - `MockitoJUnitRunner` for automatic mock initialization

2. **Behavior Stubbing:**
   - `when().thenReturn()` - Define mock behavior
   - Flexible return value specification

3. **Verification:**
   - `verify()` - Confirm method invocations
   - `times()` - Specify expected invocation count
   - `never()` - Verify method was not called
   - `any()` - Flexible argument matching

---

## Key Learning Outcomes

### 1. Importance of Mocking
- Isolates unit under test from dependencies
- Enables testing when dependencies are unavailable
- Allows verification of interaction between components
- Speeds up test execution

### 2. Dependency Injection Benefits
- Enables easy swapping of implementations
- Facilitates testing with mocks
- Promotes loose coupling
- Improves code maintainability

### 3. Verification vs Assertion
- **Assertions** verify the OUTPUT of the method
- **Verifications** verify the BEHAVIOR (method calls)
- Both are crucial for comprehensive testing
- Prevents hardcoded solutions that bypass dependencies

### 4. Test Suite Organization
- Logical grouping improves test management
- Easier to run related tests together
- Better test reporting and organization
- Facilitates continuous integration

---

## Best Practices Demonstrated

1. ✅ **Arrange-Act-Assert Pattern** - Clear test structure
2. ✅ **Single Responsibility** - Each test verifies one behavior
3. ✅ **Descriptive Names** - Test method names clearly describe what they test
4. ✅ **Independent Tests** - Tests don't depend on each other
5. ✅ **Proper Setup/Teardown** - Using @Before for initialization
6. ✅ **Exception Testing** - Proper handling of error cases
7. ✅ **Mock Verification** - Ensuring dependencies are used correctly
8. ✅ **Edge Case Testing** - Testing empty arrays and null inputs

---

## Build and Execution

### Prerequisites
- Java JDK 8+
- Apache Maven 3.6+

### Commands
```bash
# Compile
mvn clean compile

# Run specific tests
mvn test -Dtest=ArrayFlattenerTest
mvn test -Dtest=ArrayReversorTest

# Run test suites
mvn test -Dtest=ArrayFlattenerTestSuite
mvn test -Dtest=ArrayReversorTestCases

# Run all tests
mvn test

# Build JAR
mvn package

# Run using script
./run-tests.sh
```

---

## Test Results Summary

### ArrayFlattener Tests
- ✅ Valid input test: **PASSED**
- ✅ Null input test: **PASSED**
- ✅ Test suite: **PASSED**

### ArrayReversor Tests (with Mockito)
- ✅ Valid input test with verification: **PASSED**
- ✅ Null input test with verification: **PASSED**
- ✅ Empty array test: **PASSED**
- ✅ Service invocation verified in all tests: **PASSED**
- ✅ Test suite: **PASSED**

**Overall Result: All tests PASSED ✓**

---

## Conclusion

This lab successfully demonstrated:

1. **Unit Testing Fundamentals** - Using JUnit to create comprehensive tests
2. **Mocking External Dependencies** - Using Mockito to mock unavailable services
3. **Verification Techniques** - Ensuring dependencies are properly invoked
4. **Test Organization** - Creating maintainable test suites
5. **Best Practices** - Following industry-standard testing patterns

The implementation showcases professional-level testing practices essential for maintaining high-quality, reliable software systems.

---

## References

- JUnit 4 Documentation: https://junit.org/junit4/
- Mockito Documentation: https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html
- Maven Documentation: https://maven.apache.org/guides/
- Effective Unit Testing Patterns
- Test-Driven Development Best Practices

---

**End of Report**
