import java.util.*;
public class Signed {
  public static void main(String[] args) {  
    int a;
    Scanner s=new Scanner(System.in);
    a=s.nextInt();
    if(a>0)
    {
      System.out.println("a is greater");
    }
    else if(a<0)
    {
      System.out.println("a is lesser");
    }
    else
    {
      System.out.println("zero");
    }
  }
}
