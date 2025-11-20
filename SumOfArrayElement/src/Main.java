import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        int arr[] = new int[5];
        System.out.println("enter the element of an Array: ");

        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();

        }
        int summation = sum(arr);
        System.out.println("Summation of element of an Array: "+ summation);
    }

    public static int sum(int[] arr)
    {
        int sum=0;
        System.out.println("addition operation performing on array element...");
        for(int j=0;j<arr.length;j++)
        {
            sum = sum+arr[j];
        }

        return sum;
    }
}