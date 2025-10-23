package com.lab;

import java.util.ArrayList;
import java.util.List;

/**
 * ArrayFlattener component that flattens a 2-D nested array into a 1-D array
 */
public class ArrayFlattener {
    
    /**
     * Flattens a 2-D nested array into a 1-D array
     * 
     * @param nestedArray the 2-D array to flatten
     * @return flattened 1-D array
     * @throws IllegalArgumentException if input is null
     */
    public int[] flattenArray(int[][] nestedArray) {
        if (nestedArray == null) {
            throw new IllegalArgumentException("Input array cannot be null");
        }
        
        // Calculate total size needed for flattened array
        int totalSize = 0;
        for (int[] subArray : nestedArray) {
            if (subArray != null) {
                totalSize += subArray.length;
            }
        }
        
        // Create flattened array and populate it
        int[] flattened = new int[totalSize];
        int index = 0;
        
        for (int[] subArray : nestedArray) {
            if (subArray != null) {
                for (int element : subArray) {
                    flattened[index++] = element;
                }
            }
        }
        
        return flattened;
    }
    
    /**
     * Main method for command-line testing
     */
    public static void main(String[] args) {
        ArrayFlattener flattener = new ArrayFlattener();
        
        // Example usage
        int[][] input = {{1, 3}, {0}, {4, 5, 9}};
        int[] output = flattener.flattenArray(input);
        
        System.out.print("Input: [[1,3], [0], [4,5,9]]\nOutput: [");
        for (int i = 0; i < output.length; i++) {
            System.out.print(output[i]);
            if (i < output.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
