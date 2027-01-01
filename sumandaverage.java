import java.util.Scanner;
public class sumandaverage{
    public static void main(String args[])
    {
        Scanner input=new Scanner(System.in);
        System.out.println("welcome to average and sum");
        System.out.println("Enter array size");
        int size=input.nextInt();
        int [] arr = new int[size];
        System.out.println("enter array elements");
        for(int i=0;i<size;i++){
            arr[i]=input.nextInt();

        }
        int sum=0;
        for(int i=0;i<size;i++){
            
            sum=sum+arr[i];

        }
        double average=(double)sum/size;
            
        System.out.println("Sum= " + sum);
        System.out.println("average" + average);
    }
}