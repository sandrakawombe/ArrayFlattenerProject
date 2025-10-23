package com.lab;

import org.junit.Test;
import org.junit.Before;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for ArrayReversor component using Mockito to mock ArrayFlattenerService
 */
@RunWith(MockitoJUnitRunner.class)
public class ArrayReversorTest {
    
    @Mock
    private ArrayFlattenerService mockFlattenerService;
    
    private ArrayReversor reversor;
    
    @Before
    public void setUp() {
        reversor = new ArrayReversor(mockFlattenerService);
    }
    
    /**
     * Test case (a): When the input is a legit 2-D nested array [[1,3], [0], [4,5,9]]
     */
    @Test
    public void testReverseArray_ValidInput() {
        // Arrange
        int[][] input = {{1, 3}, {0}, {4, 5, 9}};
        int[] flattenedArray = {1, 3, 0, 4, 5, 9};
        int[] expected = {9, 5, 4, 0, 3, 1};
        
        // Configure the mock to return the flattened array when called
        when(mockFlattenerService.flattenArray(input)).thenReturn(flattenedArray);
        
        // Act
        int[] result = reversor.reverseArray(input);
        
        // Assert
        assertArrayEquals("Reversed array should match expected output", expected, result);
        assertEquals("Reversed array length should be 6", 6, result.length);
        
        // Verify that the ArrayFlattenerService was indeed invoked
        verify(mockFlattenerService, times(1)).flattenArray(input);
        System.out.println("✓ Verified: ArrayFlattenerService.flattenArray() was invoked exactly once");
    }
    
    /**
     * Test case (b): When the input is null
     */
    @Test(expected = IllegalArgumentException.class)
    public void testReverseArray_NullInput() {
        // Arrange
        int[][] input = null;
        
        // Act
        try {
            reversor.reverseArray(input);
        } finally {
            // Assert - Verify that the service was NOT invoked since validation happens first
            verify(mockFlattenerService, never()).flattenArray(any());
            System.out.println("✓ Verified: ArrayFlattenerService.flattenArray() was not invoked for null input");
        }
        
        // The exception should be thrown by the reverseArray method
    }
    
    /**
     * Additional test to verify mock behavior with empty input
     */
    @Test
    public void testReverseArray_EmptyArray() {
        // Arrange
        int[][] input = {};
        int[] flattenedArray = {};
        int[] expected = {};
        
        // Configure the mock
        when(mockFlattenerService.flattenArray(input)).thenReturn(flattenedArray);
        
        // Act
        int[] result = reversor.reverseArray(input);
        
        // Assert
        assertArrayEquals("Empty array should remain empty after reversal", expected, result);
        
        // Verify service invocation
        verify(mockFlattenerService, times(1)).flattenArray(input);
        System.out.println("✓ Verified: ArrayFlattenerService.flattenArray() was invoked for empty array");
    }
}
