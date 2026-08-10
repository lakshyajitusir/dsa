import java.util.Scanner;
class Lcm{
	public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
	System.out.print("enter first number");
	int first = input.nextInt();
     System.out.print("enter second number");
     int second = input.nextInt();	
     int lcm = Lcm(first,second);
     System.out.println("Lcm of numbers is:"+lcm);

 }
 public static int Lcm(int first,int second){
 	int i,factor;
 	while (first>second){
 		for (i=1;i<=first;i++)
 			if (first%i==0 && second%i==0)
 				factor=factor*i;
 		i+=1;
 	return factor;

 	}
 }
}