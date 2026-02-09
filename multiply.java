import java.util.Scanner;
class multiply{
  public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the table you want to multiply:");
    int a=sc.nextInt();
    System.out.println("Enter the range:");
    int b=sc.nextInt();
    int c=sc.nextInt();
    for (c=0;c<=b;c++){
      System.out.println(a+"*"+c+"="+a*c);
    }
  }
}