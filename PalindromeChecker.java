import java.util.Scanner;
public class PalindromeChecker
 {
    public static void main(String[] args)
    {
        Scanner sc =new Scanner(System.in);
        System.out.print("enter a number: ");
        int n=sc.nextInt();
        int r=0;
        int original=n;
        while(n>0)
        {
            int digit=n%10;
            r=r*10+digit;
            n=n/10;
        }
        if(r==original)
        {
            System.out.println("it is a palindrome");

        }
        else{
            System.out.println("it is not a palindrome");
        }
        sc.close();
    }
}
