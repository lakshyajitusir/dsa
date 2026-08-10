class ThisEx1
{
	int a; //instance variable
     ThisEx1()
     {
     	int b=10; //local variable 
     	this.a=b;
     }
	public static void main(String arg[])
	{
        ThisEx1 ob=new ThisEx1();
        System.out.println(ob.a);
	}
}

