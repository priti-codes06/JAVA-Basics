import java.util.Scanner;
public class prime{
public static void main(String[]args){
Scanner input= new Scanner(System.in);
System.out.println("enter a number");
int number=input.nextInt();
prime(number);



}
public static void prime(int number){
     int i=1;
     int count=0;
while(i<=number){
    if(number%i==0){
count++;
}
i++;
}
    if(count==2){
        
        System.out.println("prime number");
}else{
       System.out.println("not prime number");
}
}
}