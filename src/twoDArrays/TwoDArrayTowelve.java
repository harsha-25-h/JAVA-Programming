package twoDArrays;
//
//public class TwoDArrayTowelve {
//	    public static void main(String[] args) {
//	        int size = 5;
//	        int[][] arr = new int[size][size];
//	        int num = 1;
//	        
//	        // Fill the array in the desired pattern
//	        for (int i = 0; i < size; i++) {
//	            if (i % 2 == 0) { // Even rows
//	                for (int j = 0; j < size; j++) {
//	                    arr[j][i] = num++;
//	                }
//	            } else { // Odd rows
//	                for (int j = size - 1; j >= 0; j--) {
//	                    arr[j][i] = num++;
//	                }
//	            }
//	        }
//	        
//	        // Print the array
//	        for (int i = 0; i < size; i++) {
//	            for (int j = 0; j < size; j++) {
//	                System.out.print(arr[i][j] + " ");
//	            }
//	            System.out.println();
//	        }
//	    }
//}

public class TwoDArrayTowelve{

    public static void main(String[] args) {
        int size = 5;
        int[][] arr = new int[size][size];
        int num = 1;

        // 1. Fill the array in a column-wise snake pattern
        // i iterates through the columns (0 to size-1)
        for (int i = 0; i < size; i++) {
            
            // Check if the current column index (i) is even (0, 2, 4...)
            if (i % 2 == 0) {
                // Even columns: Fill Down (j goes from 0 to size-1)
                // arr[j][i] - 'j' is the row, 'i' is the fixed column
                for (int j = 0; j < size; j++) {
                    arr[j][i] = num++;
                }
            } else {
                // Odd columns: Fill Up (j goes from size-1 down to 0)
                // arr[j][i] - 'j' is the row, 'i' is the fixed column
                for (int j = size - 1; j >= 0; j--) {
                    arr[j][i] = num++;
                }
            }
        }

        // 2. Print the array (Standard row-wise traversal for output)
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                // Use printf for aligned output
                System.out.printf("%4d", arr[i][j]); 
            }
            System.out.println();
        }
    }
}
