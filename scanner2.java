import java.util.Scanner;
class readdata
{
   public static void main(String [] args)
   {
      Scanner Sc=new Scanner(System.in);
  
      System.out.println("enter the first name");
      String n1=Sc.nextLine();
    
      System.out.println("enter the last name");
      String n2=Sc.nextLine();
  
      String ans=n1+" "+n2;
      System.out.println("full name is "+ans);
    }
}