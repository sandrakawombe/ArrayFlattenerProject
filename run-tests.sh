#!/bin/bash

# Lab Assignment 11 - Test Runner Script

echo "========================================="
echo "Lab Assignment 11: JUnit & Mockito Tests"
echo "========================================="
echo ""

# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Function to print colored output
print_step() {
    echo -e "${BLUE}>>> $1${NC}"
}

print_success() {
    echo -e "${GREEN}✓ $1${NC}"
}

print_warning() {
    echo -e "${YELLOW}⚠ $1${NC}"
}

# Step 1: Clean and compile
print_step "Step 1: Cleaning and compiling the project..."
mvn clean compile
if [ $? -eq 0 ]; then
    print_success "Compilation successful"
else
    echo "Compilation failed!"
    exit 1
fi

echo ""
echo "========================================="
echo "PART 1: ArrayFlattener Tests"
echo "========================================="
echo ""

# Step 2: Run ArrayFlattener tests
print_step "Step 2: Running ArrayFlattener unit tests..."
mvn test -Dtest=ArrayFlattenerTest
if [ $? -eq 0 ]; then
    print_success "ArrayFlattener tests passed"
else
    print_warning "ArrayFlattener tests failed"
fi

echo ""
print_step "Step 3: Running ArrayFlattener test suite..."
mvn test -Dtest=ArrayFlattenerTestSuite
if [ $? -eq 0 ]; then
    print_success "ArrayFlattener test suite passed"
else
    print_warning "ArrayFlattener test suite failed"
fi

echo ""
echo "========================================="
echo "PART 2: ArrayReversor Tests (with Mockito)"
echo "========================================="
echo ""

# Step 4: Run ArrayReversor tests
print_step "Step 4: Running ArrayReversor unit tests with Mockito mocking..."
mvn test -Dtest=ArrayReversorTest
if [ $? -eq 0 ]; then
    print_success "ArrayReversor tests passed"
else
    print_warning "ArrayReversor tests failed"
fi

echo ""
print_step "Step 5: Running ArrayReversor test suite..."
mvn test -Dtest=ArrayReversorTestCases
if [ $? -eq 0 ]; then
    print_success "ArrayReversor test suite passed"
else
    print_warning "ArrayReversor test suite failed"
fi

echo ""
echo "========================================="
echo "ALL TESTS"
echo "========================================="
echo ""

# Step 6: Run all tests
print_step "Step 6: Running all tests together..."
mvn test
if [ $? -eq 0 ]; then
    print_success "All tests passed!"
else
    print_warning "Some tests failed"
fi

echo ""
echo "========================================="
echo "BUILDING JAR"
echo "========================================="
echo ""

# Step 7: Package the project
print_step "Step 7: Packaging the project into JAR..."
mvn package
if [ $? -eq 0 ]; then
    print_success "JAR file created successfully"
    echo ""
    echo "JAR location: target/array-flattener-project-1.0-SNAPSHOT.jar"
else
    print_warning "Packaging failed"
fi

echo ""
echo "========================================="
echo "RUNNING APPLICATIONS"
echo "========================================="
echo ""

# Step 8: Run ArrayFlattener application
print_step "Step 8: Running ArrayFlattener application..."
echo ""
java -cp target/array-flattener-project-1.0-SNAPSHOT.jar com.lab.ArrayFlattener

echo ""
print_step "Step 9: Running ArrayReversor application..."
echo ""
java -cp target/array-flattener-project-1.0-SNAPSHOT.jar com.lab.ArrayReversor

echo ""
echo "========================================="
echo "Test execution completed!"
echo "========================================="
