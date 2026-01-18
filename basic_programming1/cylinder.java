import java.util.Scanner;
class cylinder
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter r:-");
		int r=sc.nextInt();
		System.out.println("Enter h:-");
		int h=sc.nextInt();
		double volume=3.14*r*r*h;
		System.out.println("volume of cylinder:-"+volume);
	}
}