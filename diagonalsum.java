import java.util.Scanner;
public class diagonalsum{
public static void main(String []args){
Scanner input =new Scanner (System.in);
int n = input.nextInt();
int[][] arr=new int[n][n];
System.out.println("enter"+ n +"element");
for(int i=0;i<n;i++){
   for(int j=0;j<n;j++){
     arr[i][j]=input.nextInt();
}
}
    int maindiagonal=0;
     int seconddiagonal=0;
for(int i=0;i<n;i++){
maindiagonal = maindiagonal + arr[i][i];
seconddiagonal = seconddiagonal + arr[i][n-1-i];
}

System.out.println("maindiagonal sum = " + maindiagonal);
System.out.println("seconddiagonal sum = "+ seconddiagonal);
int total=maindiagonal+seconddiagonal;

if(n%2!=0){
total=total-arr[n/2][n/2];
}
System.out.println("Both diagonal sum = "+ total);


}
}