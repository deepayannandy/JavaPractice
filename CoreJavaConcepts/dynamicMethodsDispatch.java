package CoreJavaConcepts;

class dad{
    void whichPhoneYouHave(){
        System.out.println("I have Iphone 12");
    }
}
class son extends dad{
    void whichPhoneYouHave(){
        System.out.println("I have Iphone 15");
    }
}
public class dynamicMethodsDispatch {
    public static void main(String[] args){
       dad human1= new dad();
       son human2= new son();
       dad human3= new son();
       
       human1.whichPhoneYouHave();
       human2.whichPhoneYouHave();
       human3.whichPhoneYouHave();

}}