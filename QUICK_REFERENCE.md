# Quick Reference Guide - Lab Assignment 11

## 🚀 Quick Start

### Option 1: Run Everything (Recommended)
```bash
cd ArrayFlattenerProject
./run-tests.sh
```

### Option 2: Manual Commands
```bash
# Build project
mvn clean compile

# Run Part 1 tests
mvn test -Dtest=ArrayFlattenerTest
mvn test -Dtest=ArrayFlattenerTestSuite

# Run Part 2 tests
mvn test -Dtest=ArrayReversorTest
mvn test -Dtest=ArrayReversorTestCases

# Run all tests
mvn test
```

---

## 📋 Test Cases Checklist

### Part 1: ArrayFlattener
- [ ] Test (a): Valid 2-D array `[[1,3], [0], [4,5,9]]` → `[1,3,0,4,5,9]`
- [ ] Test (b): Null input → `IllegalArgumentException`
- [ ] Test Suite: ArrayFlattenerTestSuite

### Part 2: ArrayReversor with Mockito
- [ ] Test (a): Valid 2-D array `[[1,3], [0], [4,5,9]]` → `[9,5,4,0,3,1]`
- [ ] Test (b): Null input → `IllegalArgumentException`
- [ ] Verification: Service called in test (a)
- [ ] Verification: Service NOT called in test (b)
- [ ] Test Suite: ArrayReversorTestCases

---

## 🔑 Key Code Snippets

### ArrayFlattener - flattenArray()
```java
public int[] flattenArray(int[][] nestedArray) {
    if (nestedArray == null) {
        throw new IllegalArgumentException("Input array cannot be null");
    }
    // Calculate size, create array, populate, return
}
```

### ArrayReversor - reverseArray()
```java
public int[] reverseArray(int[][] nestedArray) {
    if (nestedArray == null) {
        throw new IllegalArgumentException("Input array cannot be null");
    }
    int[] flattened = flattenerService.flattenArray(nestedArray);
    // Reverse and return
}
```

### JUnit Test Structure
```java
@Test
public void testMethod_Scenario() {
    // Arrange
    int[][] input = {{1, 3}, {0}, {4, 5, 9}};
    int[] expected = {1, 3, 0, 4, 5, 9};
    
    // Act
    int[] result = component.method(input);
    
    // Assert
    assertArrayEquals(expected, result);
}
```

### Mockito Mock Setup
```java
@RunWith(MockitoJUnitRunner.class)
public class MyTest {
    @Mock
    private MyService mockService;
    
    @Before
    public void setUp() {
        component = new MyComponent(mockService);
    }
    
    @Test
    public void testWithMock() {
        // Arrange
        when(mockService.method(input)).thenReturn(output);
        
        // Act
        int[] result = component.method(input);
        
        // Assert
        assertArrayEquals(expected, result);
        verify(mockService, times(1)).method(input);
    }
}
```

---

## 📊 Project Structure

```
ArrayFlattenerProject/
├── src/main/java/com/lab/
│   ├── ArrayFlattener.java          ← Part 1: Main component
│   ├── ArrayFlattenerService.java   ← Part 2: Service interface (mocked)
│   └── ArrayReversor.java           ← Part 2: Main component
│
├── src/test/java/com/lab/
│   ├── ArrayFlattenerTest.java      ← Part 1: Unit tests
│   ├── ArrayFlattenerTestSuite.java ← Part 1: Test suite
│   ├── ArrayReversorTest.java       ← Part 2: Unit tests with Mockito
│   └── ArrayReversorTestCases.java  ← Part 2: Test suite
│
└── pom.xml                          ← Maven dependencies (JUnit, Mockito)
```

---

## 🎯 Important Concepts

### JUnit Annotations
| Annotation | Purpose |
|------------|---------|
| `@Test` | Marks a test method |
| `@Before` | Runs before each test |
| `@Test(expected = Exception.class)` | Tests for exceptions |
| `@RunWith(Suite.class)` | Creates a test suite |
| `@SuiteClasses({...})` | Specifies suite contents |

### Mockito Methods
| Method | Purpose |
|--------|---------|
| `@Mock` | Creates a mock object |
| `when().thenReturn()` | Stubs method behavior |
| `verify()` | Checks method was called |
| `times(n)` | Specifies call count |
| `never()` | Verifies not called |
| `any()` | Matches any argument |

---

## ⚠️ Common Issues

### Issue 1: Tests not running
**Solution:** Ensure Maven dependencies are downloaded
```bash
mvn dependency:resolve
```

### Issue 2: Compilation errors
**Solution:** Check Java version
```bash
java -version  # Should be 8+
```

### Issue 3: Mock not working
**Solution:** Ensure `@RunWith(MockitoJUnitRunner.class)` is present

---

## ✅ Verification Checklist

Before submission, verify:

- [ ] All files created and in correct locations
- [ ] Code compiles without errors: `mvn compile`
- [ ] All Part 1 tests pass: `mvn test -Dtest=ArrayFlattenerTest`
- [ ] All Part 2 tests pass: `mvn test -Dtest=ArrayReversorTest`
- [ ] Test suites work: `mvn test`
- [ ] Mock verifications included in Part 2 tests
- [ ] Command-line apps run: `java -cp target/*.jar com.lab.ArrayFlattener`
- [ ] README.md is complete
- [ ] LAB_REPORT.md explains implementation

---

## 📝 Expected Test Output

```
Running com.lab.ArrayFlattenerTest
✓ testFlattenArray_ValidInput
✓ testFlattenArray_NullInput

Running com.lab.ArrayReversorTest
✓ Verified: ArrayFlattenerService.flattenArray() was invoked exactly once
✓ testReverseArray_ValidInput
✓ Verified: ArrayFlattenerService.flattenArray() was not invoked for null input
✓ testReverseArray_NullInput

Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
```

---

## 🎓 Learning Objectives Achieved

✅ Implement unit tests with JUnit framework  
✅ Create mock objects with Mockito  
✅ Use dependency injection for testability  
✅ Verify service invocations  
✅ Create comprehensive test suites  
✅ Handle edge cases (null, empty)  
✅ Follow AAA (Arrange-Act-Assert) pattern  
✅ Practice professional testing standards  

---

## 📚 Additional Resources

- **JUnit 4 User Guide:** https://junit.org/junit4/
- **Mockito Tutorial:** https://site.mockito.org/
- **Maven in 5 Minutes:** https://maven.apache.org/guides/getting-started/maven-in-five-minutes.html

---

**Need Help?**
- Check README.md for detailed documentation
- Read LAB_REPORT.md for implementation details
- Review test files for examples
- Run `./run-tests.sh` for automated testing

---

*Last Updated: October 23, 2025*
