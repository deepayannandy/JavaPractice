package DSA.Searching;

public class LinearSearch {
    public static void main(String[] args){
        int[] inputArray= {80, 25 ,50 ,77, 8, 9 ,82, 16, 39, 37};
        int target= 9;
        // //create an array with random data
        // for(int index= 0; index<inputArray.length;index++){
        //     inputArray[index]=(int)( Math.random()*100);;
        // }
        //Show the array with random data
        System.out.println("Input Array: ");
        for(int index= 0; index<inputArray.length;index++){
            System.out.print(inputArray[index]+" ");
        } 

        System.out.println();

        int result= linearSearchFunction(inputArray, target);
        if(result==-1)
            System.out.println(target+" not found in the inputList.");
        else
            System.out.println(target+" item found at index: "+result);

        
    }
    public static int linearSearchFunction(int[] inputArray, int target){
            for(int index= 0; index<inputArray.length;index++){
               if(inputArray[index]==target)
                return index;
            }
            return -1;
        }
}
