import java.util.Scanner;
  public class arrayoccurance{
   public static void main(string[] args){
      Scanner input=new Scanner(System.in);
     System.out.println("enter size");
     int size=input.nextInt();
    int [] arr = new int[size];
    System.out.println("enter" + n + "elements");
    for(int i=1; i<=size; i++);
    {
     arr[i]=input.nextInt();
}
    System.out.println("Enter element to search");
    int search=input.nextInt();

      int count =0;
for(int i=0;i<=size;i++){
     if(arr[i]==search){
      count++;
}
}
System.out.println(search + "occurs" +"times");

    }
}
     