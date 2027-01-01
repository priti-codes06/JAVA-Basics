import java.util.Scanner;
  public class interest{
  public static void main (String[] args){
   Scanner input = new Scanner(System.in);
   System.out.println("welcome calculating simple interest:");
   System.out.println("enter the price:");
   double price=input.nextDouble();
   System.out.println("enter the time:");
double time= input.nextDouble();
System.out.println("enter the rate");
double rate = input.nextDouble();
double interest=(price*time*rate)/100;
System.out.println("simple interest is:" + interest);

   }
 } 