package com.lab;

/**
 * Remote service interface for flattening arrays
 * This service is remote/unavailable and will be mocked in tests
 */
public interface ArrayFlattenerService {
    
    /**
     * Flattens a 2-D nested array into a 1-D array
     * 
     * @param nestedArray the 2-D array to flatten
     * @return flattened 1-D array
     */
    int[] flattenArray(int[][] nestedArray);
}
