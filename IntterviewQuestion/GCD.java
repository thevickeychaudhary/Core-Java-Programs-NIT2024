package IntterviewQuestion;

public class GCD {
    public static int findGCD(int a, int b) 
    {
   
     
        while (b != 0) 
        {
            int temp = b; // 8
            b = a % b;
            a = temp;  // 8
            System.out.println(a);
        }
        
    
     // System.out.println(a);
      return a;
    }
   

    public static void main(String[] args) {
        int num1 = 50, num2 = 8;
        System.out.println("GCD of " + num1 + " and " + num2 + " is: " + findGCD(num1, num2));
    }
}
