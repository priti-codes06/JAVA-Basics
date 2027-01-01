import java.util.Scanner;
class agegrade{
public static void main(String [] arg){
 Scanner input=new Scanner(System.in);
System.out.println("welcome to age grade");

int age=input.nextInt();
if(age<13)
System.out.println("child");
else if(age<20)
System .out.println("teen");
else if(age<60)
System.out.println("adult");
else
System.out.println("senior");
}
}
 