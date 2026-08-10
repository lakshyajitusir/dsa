class ThisEx2
{
	int a; //instance variable
     ThisEx2(int a)
     {
     	
     	this.a=a;
     }
	public static void main(String arg[])
	{
        ThisEx2 ob=new ThisEx2(20);
        System.out.println(ob.a);
	}
}