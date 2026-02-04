import java.util.Scanner;
class alphabet
{
   public static void main(String[] args){
    
   Scanner sc=new Scanner(System.in);
   System.out.println("enter the alphabet");
  
   char ch=sc.next().charAt(0);
   
   String op = (ch>=65 && ch<=90 || ch>=97 && ch<=122)?
     (ch + "is a alphabet"):
     (ch + "is not a alphabet");

      System.out.println(op);
   }
}
