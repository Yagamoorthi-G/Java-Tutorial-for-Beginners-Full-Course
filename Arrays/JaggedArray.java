package Arrays;

/*
 *  JAGGED ARRAY :
 *          each rows and columns have different size
 *              eg: row 1 has 3 column, row 2 has 5 column, row 3 has 2 column......
 *                          //  1   2   3
 *                          //  4   5   6   7   8    
 *                          //  9   0  
 * 
 */
class JaggedArray {
    public static void main(String[] args) {

        int arr[][] = new int[3][4];

        // here we giving different size ti each row
        arr[0] = new int[3]; // row 0 has 3 colmns..
        arr[1] = new int[5];
        arr[2] = new int[2];

        for (int i = 0; i < arr.length; i++) { // show no of rows we have
            System.out.println(" ");
            for (int j = 0; j < arr[i].length; j++) { // show every row size

                arr[i][j] = (int) (Math.random() * 10); // to generate random values for array element

            }
        }

        // enchaned for loop - we don't need to mention size anywere, it automatically
        // denotes the size
        // for (int n[] : arr) {
        //     for (int m : n) {
        //         System.out.print(m + " ");
        //     }
        //     System.err.println();
        // }
    }
}
