import java.util.Scanner;
public class floatmultiplication{  
     public static void main(String[]args)  {

      Scanner input = new Scanner(System.in);
      System.out.println(" we are doing floating multiplication\n");
      System.out.println("enter first decimal number");
      double first=input.nextDouble();
      System.out.println("enter second decimal number");
      double second=input.nextDouble();
      double mul = first * second;
      System.out.println("\n Result is:" + mul);
}
}

      