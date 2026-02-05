import java.util.Scanner;

public class SumNaturalno{

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int sum = 0 ;
   

        System.out.println("enter a N : ");
        int n = sc.nextInt();

        for (int i=1; i<=n; i++)
            sum = sum + i;

        System.out.println("sum of natural number is :" +sum);




    }
}