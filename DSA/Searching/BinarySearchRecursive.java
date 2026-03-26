package DSA.Searching;

public class BinarySearchRecursive {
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

        int result= binarySearchFunction(inputArray, target,0, inputArray.length-1);
        if(result==-1)
            System.out.println("\n"+target+" not found in the inputList.");
        else
            System.out.println("\n"+target+" item found at index: "+result);
    }

    private static int binarySearchFunction(int[] inputArray, int target, int left , int right) {
        int mid = (left+right)/2;
        if(left<=right)
            {
                if(target== inputArray[mid])
                    return mid;
                else if(inputArray[mid]<target)
                    return binarySearchFunction(inputArray, target,mid+1, right);
                else
                    return binarySearchFunction(inputArray, target,left, mid-1);
            }
        else
            return -1;
    }
}
