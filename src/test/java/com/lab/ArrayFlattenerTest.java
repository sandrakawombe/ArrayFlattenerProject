package com.lab;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

/**
 * Unit tests for ArrayFlattener component
 */
public class ArrayFlattenerTest {
    
    private ArrayFlattener flattener;
    
    @Before
    public void setUp() {
        flattener = new ArrayFlattener();
    }
    
    /**
     * Test case (a): When the input is a legit 2-D nested array [[1,3], [0], [4,5,9]]
     */
    @Test
    public void testFlattenArray_ValidInput() {
        // Arrange
        int[][] input = {{1, 3}, {0}, {4, 5, 9}};
        int[] expected = {1, 3, 0, 4, 5, 9};
        
        // Act
        int[] result = flattener.flattenArray(input);
        
        // Assert
        assertArrayEquals("Flattened array should match expected output", expected, result);
        assertEquals("Flattened array length should be 6", 6, result.length);
    }
    
    /**
     * Test case (b): When the input is null
     */
    @Test(expected = IllegalArgumentException.class)
    public void testFlattenArray_NullInput() {
        // Arrange
        int[][] input = null;
        
        // Act
        flattener.flattenArray(input);
        
        // Assert - expecting IllegalArgumentException to be thrown
    }
}
