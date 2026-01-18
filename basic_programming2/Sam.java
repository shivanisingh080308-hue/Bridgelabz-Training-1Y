import java.util.Scanner;
class Sam{
public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter maths no");
	int a=sc.nextInt();
	System.out.println("Enter physics no");
	int b=sc.nextInt();
	System.out.println("Enter chemistry no");
	int c=sc.nextInt();
	double avg=(a+b+c)/3;
	System.out.println("average of sum is="+avg);
}
}