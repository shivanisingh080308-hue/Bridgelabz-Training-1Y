import java.util.Scanner;
class Circle
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of r:-");
		int r=sc.nextInt();
		double area=3.14*r*r;
		System.out.println("area of circle:-"+area);
	}
}
	