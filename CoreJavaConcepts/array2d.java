package CoreJavaConcepts;

public class array2d {
    public static void main(String[] args){
        int[][] twoDArray= new int[10][10];
        for(int i=0;i<twoDArray.length;i++){
            for(int j=0;j<twoDArray[i].length;j++){
                twoDArray[i][j]= (int)(Math.random()*100);
            }
        }

         for(int i=0;i<twoDArray.length;i++){
            for(int j=0;j<twoDArray[i].length;j++){
                System.out.print("\t"+twoDArray[i][j]);

            }
            System.out.println("");
        }
    }
}
