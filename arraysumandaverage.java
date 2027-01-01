import java.util.Scanner;
public class arraysumaverage{
  
  public static void main(String []args){
    Scanner input=new Scanner(System.in);
    System.out.println("welcome to calculate average sum");
    System.out.println("enter the size ");
    int size=input.nextInt();
    int [] num= new int[size];
    System.out.println("enter" + size + "element");
    for(int i=0 ; i<size ;i++){
num[i]=input.nextInt();

}
  int sum=0;
  for(int i=0;i<size;i++){
    sum = sum + num[i];
}

double average=(double)sum/size;
System.out.println("average=" + average);
}
}