import java.util.Scanner;
public class arithmetic {
   public static void main(String args[]){
     Scanner input = new Scanner(System.in);
     System.out.println("enter first number");
     int first =input. nextInt();
     System .out.println("enter second number");
      int second =input.nextInt();
       int sum = first + second ;
       int sub = first - second;
       int mul= first * second;
      int div=first / second;
       int mod=first % second;
    System .out.println("addition is:" + sum);
    System.out.println("subtraction is:" +sub);
    System.out.println("multiplication is:" + mul);
     System.out.println("division is:" + div);
     System.out.println("modulus is:" + mod);

}
}