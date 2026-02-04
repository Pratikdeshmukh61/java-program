//upper case,lower case or not 

import java.util.Scanner;
class alphabet
{
   public static void main(String[] args){
    
   Scanner sc=new Scanner(System.in);
   System.out.println("enter the special charcter");
  
   char ch=sc.next().charAt(0);
   
   String op = (ch>=65 && ch<=90)?
               (ch + "is upper case"):
               (ch>=97 && ch<=122)?
               (ch + "is lower case"):
               (ch + "is not a alphabet");

      System.out.println(op);
   }
}
