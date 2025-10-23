package com.lab;

/**
 * ArrayReversor component that reverses a flattened 2-D nested array
 * Uses ArrayFlattenerService to flatten the array before reversing
 */
public class ArrayReversor {
    
    private ArrayFlattenerService flattenerService;
    
    /**
     * Constructor with dependency injection
     * 
     * @param flattenerService the service to use for flattening arrays
     */
    public ArrayReversor(ArrayFlattenerService flattenerService) {
        this.flattenerService = flattenerService;
    }
    
    /**
     * Reverses a flattened 2-D nested array
     * First flattens the array using ArrayFlattenerService, then reverses it
     * 
     * @param nestedArray the 2-D array to flatten and reverse
     * @return flattened and reversed 1-D array
     * @throws IllegalArgumentException if input is null
     */
    public int[] reverseArray(int[][] nestedArray) {
        if (nestedArray == null) {
            throw new IllegalArgumentException("Input array cannot be null");
        }
        
        // Use the flattener service to flatten the array
        int[] flattened = flattenerService.flattenArray(nestedArray);
        
        // Reverse the flattened array
        int[] reversed = new int[flattened.length];
        for (int i = 0; i < flattened.length; i++) {
            reversed[i] = flattened[flattened.length - 1 - i];
        }
        
        return reversed;
    }
    
    /**
     * Main method for command-line testing
     */
    public static void main(String[] args) {
        // Create a simple implementation of the service for demonstration
        ArrayFlattenerService service = new ArrayFlattenerService() {
            @Override
            public int[] flattenArray(int[][] nestedArray) {
                if (nestedArray == null) {
                    throw new IllegalArgumentException("Input array cannot be null");
                }
                
                int totalSize = 0;
                for (int[] subArray : nestedArray) {
                    if (subArray != null) {
                        totalSize += subArray.length;
                    }
                }
                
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
        };
        
        ArrayReversor reversor = new ArrayReversor(service);
        
        // Example usage
        int[][] input = {{1, 3}, {0}, {4, 5, 9}};
        int[] output = reversor.reverseArray(input);
        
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
