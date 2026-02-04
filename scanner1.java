import java.util.Scanner;
class readdata
{
   public static void main(String [] args)
   {
      Scanner Sc=new Scanner(System.in);
  
      System.out.println("enter the first number");
      int n1=Sc.nextInt();
    
      System.out.println("enter the first number");
      int n2=Sc.nextInt();
  
      int ans=n1+n2;
      System.out.println("the num of"+n1+"and"+n2+"is:"+ans);
    }
}