import java.util.Scanner;
class profit
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter CP:-");
		int CP=sc.nextInt();
		System.out.println("Enter SP:-");
		int SP=sc.nextInt();
		int profit=SP-CP;
		System.out.println("Find Profit:-"+profit);
		double profit_percentage=(profit*100)/CP;
		System.out.println("Find profit percentage:-"+profit_percentage);
	}
}