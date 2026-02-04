//vowel & consunent 

import java.util.Scanner;
class vowel{
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
         
         System.out.println("enter the alphabet & vowel");
          char ch=sc.next().charAt(0);
     
        String op =(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')?
                  (ch + " is a vowel"):
                  (ch +"is a consunent");
          
         System.out.println(op);
   }
}         