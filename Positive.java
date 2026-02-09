import java.util.Scanner;
public class Positive {
  public static void main(String[] args) { 
    int mark;
    System.out.println("Enter your Mark");
    Scanner s=new Scanner(System.in);
    mark=s.nextInt();
    
    if(mark>0)
    {
      System.out.println("it is positive");
    }
    else if(mark<0)
    {
      System.out.println("it is negative");
    }
    else
    {
      System.out.println("zero");
    }
  }
}
