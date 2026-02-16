package Loops;
/*
 *      FOREACH \ ENHANCEDFOR LOOP:
 *          only works with array and array type of data
 *          less steps compared to for loop
 *          we don't need initialize, increment/decrement the loop
 *          
 *          SYNTAX:
 *                  for(dataType variableName : arrayName) {
 *                          System.out.println(variableName);
 *                  }
 *      
 */
class ForEachloop {
    public static void main(String[] args) {

        int arr[] = {1,2,3,4,5};
        
        //variableName : arrayname
        for(int n : arr) {
            System.out.println(n);
        }

    }
}
