import java.util.Scanner;
    class mark{
   public static void main(String[] args){
     
Scanner input=new Scanner (System.in);
  double mark=input.nextDouble();
  if(mark>90)
    
    System .out.println("A");
  else if(mark>75)
    System.out.println("B");
  else if(mark>60)
   System.out.println("c");
  else if(mark>30)
  System.out.println("d");
  else
  System.out.println("f");
}
}