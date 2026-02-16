package Arrays;
/*
 *  MULTI-DIMENSIONAL ARRAY(2-D ARRAY)
 *       multidimensional array is an array of arrays
 *       it useful when we want to store data as a tabular form, like a table with rows and columns
 *       To create a two-dimensional array, add each array within its own set of curly braces
 * 
 * 
 *        Initialization of array : datatype arrayname[][] = {  {1,2,3}, {4,5,6}, {7,8,9} } ; 
 *        
 *        Dynamic/Delcaration of array : datatype arrayname[row][column] = new arrayname[row size][column size)];
 *                                                r  c        
 *                                      arrayname[0][0] = 1;                  
 *                                      arrayname[0][1] = 2;                       0    1    2     
 *                                      arrayname[0][2] = 3;                0  //  1    2    3
 *                                                r  c
 *                                      arrayname[1][0] = 4;                    
 *                                      arrayname[1][1] = 5;                       0    1    2          
 *                                      arrayname[1][2] = 6;                1  //  4    5    6
 *                                                r  c
 *                                      arrayname[2][0] = 7;                    
 *                                      arrayname[2][1] = 8;                       0    1     2   
 *                                      arrayname[2][2] = 9;                2  //  7    8    9
 *                                                
 *                                               
 * 
 *            
 * 
*/
class DimensionMultiArray {
    public static void main(String[] args) {

        System.out.println("INITIALIZE");

        int num[][] = { {1,2},{3,4} };

        for(int k = 0; k < 2; k++) {
            System.out.println(" ");
            for(int l = 0; l < 2; l++) {
                System.out.print(num[k][l] + "\t");
            }
        }
        
        System.out.println("\nDYNAMIC");

        int arr[][] = new int[3][4];
  
        for (int i = 0; i < 3; i++) {
            System.out.println(" ");
            for (int j = 0; j < 4; j++) {
                arr[i][j] = (int) (Math.random() * 10); // to generate random values for array elements
                System.out.print(arr[i][j] + "\t");
                
            }
        }
    }
}
