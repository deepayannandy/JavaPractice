package DSA.Searching;

public class BinarySearch {
    public static void main(String[] args){
        int[] inputArray= {12, 25 ,27 ,47, 88, 90 ,102, 160, 189,237};
        int target= 47;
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

        int result= binarySearchFunction(inputArray, target);
        if(result==-1)
            System.out.println("\n"+target+" not found in the inputList.");
        else
            System.out.println("\n"+target+" item found at index: "+result);

    }

    public static int binarySearchFunction(int[] inputArray, int target){
        int left = 0;
        int right = inputArray.length-1;
        while(left<=right){
            int mid= (left+right)/2;
            if(inputArray[mid]==target)
                return mid;
            else if(inputArray[mid]<target)
                left= mid+1;
            else
                right= mid-1;
        }
        return -1;
    }
}
