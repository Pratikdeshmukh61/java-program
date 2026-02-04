import java.util.Scanner;
class alphabet 
{
	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("enter a char");
		char ch = sc.next().charAt(0);
		String op=
                 ((ch>=65&&ch<=90)||((ch>=97&&ch<=122))?
                  ((ch>65&&ch<=90)?
                    (ch+"it is uppercase alphabet"):
                     (ch+"it is lower alphabet")):
                   ((ch>=48&&ch<=57)?
                    (ch+"it is a digit"):
                    (ch+"is a special character)):
             System.out.println(op);
     }
}