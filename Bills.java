import java.util.Scanner;
public class Bills {
  public static void main(String[] args) { 
    int unit;
    System.out.println("enter Your unit:");
    Scanner s=new Scanner(System.in);
    unit=s.nextInt();
    int bill;
    
    if(unit<=100)
    {
      bill=unit*1;
      System.out.println("bill:"+bill);
    }
    else if(unit<=200)
    {
      bill=unit*2;
      System.out.println("bill:"+bill);
    }
    else if(unit>200)
    {
      bill=unit*3;
      System.out.println("bill:"+bill);
    }
  }
}
