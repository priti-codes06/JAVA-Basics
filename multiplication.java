import java.util.Scanner;
public class multiplication{
public static void main(String [] args){
Scanner input = new Scanner(System.in);
System.out.println("welcome multiplication table");
System.out.println("welcome enter a number");
int num=input.nextInt();
multiplication( num);

}
public static void multiplication(int num){
      int i=1;
      while(i<=10){
System.out.println(num*i);
i++;
}
}

      
}



