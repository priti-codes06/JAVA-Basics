import java.util.Scanner;
public class isArmstrong{ 
public static void main(String [] args){
Scanner input=new Scanner(System.in);
System.out.println("welcome to Armstrong number");
System.out.println("enter the number");
int number=input.nextInt();
Boolean result=isArmstrong(number);
if(result){
System.out.println("Armstrong number");
}else{
System.out.println("not Armstrong number");
}
}    
   

  public static Boolean isArmstrong(int number){
     int original=number;
     int sum=0;
     while(number!=0){
          
     int digit=number%10;
     sum=sum+digit*digit*digit;
     number=number/10;
}

return sum== original;
}
}
