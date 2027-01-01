import java.util.Scanner;
public class maximumandminimum {
    public static void main(String[] args) {
        Scanner input=new Scanner (System.in);
        System.out.println("enter size array");
        int size=input.nextInt();
        int[] arr=new int [size];
        System.out.println("enter element array");
        for(int i=0;i<size;i++){
            arr[i]=input.nextInt();
        }

        int max=arr[0];
        int min=arr[0];
        for(int i=0;i<size;i++){
           if(arr[i]>max){
            max=arr[i];
           }
            if(arr[i]<min){
                min=arr[i];

            }
           }
        System.out.println("maxmum = " + max);
        System.out.println("minmum="+ min);

    }
}
