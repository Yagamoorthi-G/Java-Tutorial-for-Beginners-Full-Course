package Arrays;
/*
 *  ARRAYS :    
 *      array is collection of similar type of data
 *      set of homogeneous values.
 *      array index starts from '0' , 0 1 2 3 .....
 *          
 *      Initialization of array : datatype arrayname[] = { , , , ,.......} ; 
 * 
 *      Dynamic/Delcaration of array : datatype arrayname[] = new datatype[size];
 *                                      arrayname[0] = 5;
 *                                      .
 *                                      .
 *                                      arrayname[4] = 19;
 *                        
 */

class Array {
    public static void main(String [] args) {


        System.out.println("Initilization");
        // index value   0  1  2  3
        int inital[] = {10,20,34,56};
        inital[1] = 99;                 //we can change the value by using index 
        System.out.println(inital[2]);  // 2 index value
        System.out.println(inital[1]);  // 1st index 20 changed to 99




        System.out.println("Dynamic/Definition");
        int num[] = new int[4];
// datatype arrayname = new datatype[value]
        num[0] = 10;
        num[1] = 16;
        num[2] = 22;
        num[3] = 28;
        for(int i=0; i<=3; i++){
            System.out.print(num[i]+"\t");
        }

    }    
}
