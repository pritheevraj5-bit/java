import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int i = n;
        int fact = 1;
        while (n>0){
          fact*=n;
          n-=1;
          
        }
        System.out.println("The Factorial of "+i+" is "+fact);
    }
}    
        