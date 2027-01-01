import java.util.Scanner;
public class palindrome{
public static void main(String[] args){
Scanner input=new Scanner (System.in);
System.out.println("welcome to palindrome");
System.out.println("enter the number");
int number=input.nextInt();
int result=palindrome(number);
if(number==result){
System.out.println("palindrome");
}else{
System.out.println("not palindrome");
}
}


  public static int palindrome(int number){
     int original=number;
     int rev=0;
     while(number!=0){
      int digit=number%10;
      rev=rev*10+digit;
      number=number/10;
}
return rev;
}
}
