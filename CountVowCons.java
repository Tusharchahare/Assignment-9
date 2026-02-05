import java.util.Scanner;

public class CountVowCons {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.println("enter a String : ");
        String str = sc.nextLine();

        int vowels = 0, consonants = 0;
        
        for ( int i = 0; i<str.length(); i++){
            char ch = str.charAt( i );

            if ((ch >= 'a' && ch<='z') || (ch >= 'A' && ch<='Z')){

                if (ch == 'a' || ch == 'e' || ch == 'o' || ch == 'u' || ch == 'i'||
                 ch == 'A' || ch == 'E' || ch == 'O' || ch == 'U' || ch == 'I' ){
                 vowels++;
                }
                else{
                  consonants++;

                }

            }
        }

        System.out.println("vowels is : "+vowels);
        System.out.println("consonants is : "+consonants);

    }
}
