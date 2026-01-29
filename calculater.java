import java.util.*;
public class calculater {

    public static float calculation(float num1,float num2 ,char n){

        
            
        switch (n) {
            case '+':
                return num1+num2;
                
            
            case '-':
                return num1-num2;
                
            case '*':
                return num1*num2;
            
            case '/':
                return num1/num2;
                
            
            default:
                return 0;
                
        }
        

    }
  public static void main(String[] args) {

    Scanner sc=new Scanner(System.in);

    System.out.print("Enter operator name=");
    char sym=sc.next().charAt(0);

    System.out.print("Enter number=");
    int num=sc.nextInt();

    System.out.print("Enter number2=");
    int num2=sc.nextInt();

    float result=calculation(num,num2,sym);
    System.out.println(result);
    
  }
}
