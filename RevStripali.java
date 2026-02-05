import java.util.Scanner;

public class RevStripali {

    public static void main (String [] args ){

        Scanner sc = new Scanner (System.in);

        System.out.println("Enter a String :");
        String str1 = sc.next();

        String a ="" ; 

        for(int i=str1.length() -1  ;  i>=0; i--){
              a += str1.charAt(i); 
        }

        System.out.println("reverse String is: " + a);

           if (str1.equals(a)) {
            System.out.println("Palindrome String");
        } else {
            System.out.println("Not a Palindrome String");
        }
    }
    
}