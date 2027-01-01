import java.util.Scanner;
public class sum{
   public static void main(String args[])
     {
     Scanner input = new Scanner(System.in);
     System.out.println("enter first number");
     int firstNum=input.nextInt();
      System.out.println("enter second number");
     int secondNum=input.nextInt();
    int sum=firstNum + secondNum;
    System.out.println("sum of your number is"+sum);
}
}
