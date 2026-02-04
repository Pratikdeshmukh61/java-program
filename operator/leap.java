//leap year 

import java.util.Scanner;
class leap{
     public static void main(String[] args){
       
      Scanner sc=new Scanner(System.in);
      System.out.println("enter the number");
   
      int num=sc.nextInt();
  
      String op=(num % 4 ==0 && num % 100 !=0  || num % 400==0) ? (num + " is leap  year "): (num + " is not leap year" );
     System.out.println(op); Scanner sc=new Scanner(System.in)
}

}