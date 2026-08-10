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
      int i = 1;
     while (true){
     	int factor = first * i;
     	if (factor % second==0){
     		return factor;
     	} 
     	i++;
     }
 }
}