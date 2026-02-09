import java.util.Scanner;
public class Great {
  public static void main(String[] args) { 
    int m,n;
    System.out.println("Enter your Mark");
    Scanner s=new Scanner(System.in);
    m=s.nextInt();
    n=s.nextInt();
    if(m>n)
    {
      System.out.println("a is greater");
    }
    else if(m<n)
    {
      System.out.println("b is greater");
    }
    else
    {
      System.out.println("zero");
    }
  }
}
