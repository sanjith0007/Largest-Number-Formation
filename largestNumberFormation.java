import java.util.Scanner;
public class largestNumberFormation {
    public static void main(String[] args) {
        Scanner lb=new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int x=lb.nextInt();
        int []arr=new int[x];
        System.out.print("Enter the numbers: ");
        for(int i=0;i<x;i++){
            arr[i]=lb.nextInt();
        }
        largestNum(arr);
        System.out.print("The largest number is: ");
        for(int num:arr){
            System.out.print(num);
        }

    }
    private static void largestNum(int[] arr){
        int i=0;
        while(i<arr.length){
            int j=i+1;
            while(j<arr.length){
                if(arr[i]>arr[j]){
                    j++;
                }
                else{
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
            i++;
        }
    }
}
