public class AppTest{
  public static void main(Strin[]args){
    int a=10;
    int b=20;
    int sum=a+b;
    System.out.println("Testing java application");
     System.out.println("Value of a: "+a);
     System.out.println("Value of b: "+b);
     System.out.println("Calculated sum: "+sum);
    if(sum==30){
       System.out.println("Test passed");
    }else{
      throw new RuntimeException("Test failed");
    }
  }
}
