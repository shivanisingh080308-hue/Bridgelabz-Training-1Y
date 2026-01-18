import java.util.Scanner;
class perimeter
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter lenght:-");
		int lenght=sc.nextInt();
		System.out.println("Enter width:-");
		int width=sc.nextInt();
		int perimeter=2*(lenght+width);
		System.out.println("find perimeter:-"+perimeter);
	}
}