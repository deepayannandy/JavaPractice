package CoreJavaConcepts;
class Calculator{
    public int add(int a, int b){
        return a+b;
    }
    public int sub(int a, int b){
        return a-b;
    }
}
class AdvancedCalculator extends Calculator{
    public int mul(int a, int b){
        return a*b;
    }
    public int div(int a, int b){
        return a/b;
    }
}
public class inheritance {
    public static void main(String[] args) {
        AdvancedCalculator calc= new AdvancedCalculator();
        System.out.println(calc.add(2,9 ));
        System.out.println(calc.sub(10, 2));
        System.out.println(calc.mul(4, 7));
        System.out.println(calc.sub(10,2 ));
    }
    
}
