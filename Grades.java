import java.util.Scanner;
public class Grades{
  public static void main(String[] args) { 
    
    int mark;
    System.out.println("Enter your Mark");
    Scanner s=new Scanner(System.in);
    mark=s.nextInt();
    
    if(mark>=90)
    {
      System.out.println("Grade A");
    }
    else if(mark>=75)
    {
      System.out.println("Grade B");
    }
    else if(mark>=60)
    {
      System.out.println("Grade C");
    }
    else if(mark>=40)
    {
      System.out.println("Grade D");
    }
    else
    {
      System.out.println("Fail");
    }
  }
  
}
