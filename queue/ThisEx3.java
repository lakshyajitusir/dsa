class ThisEx3
{
	int a,b; //instance variable
     ThisEx3(int a,int b)
     {
     	
     	this.a=a;
     	this.b=b;
     }
     void show()
     {
     	System.out.println(a+" "+b);
     }
	public static void main(String arg[])
	{
        ThisEx3 ob=new ThisEx3(10,20);
        System.out.println(ob.a+" "+ob.b);
        ob.show();
	}
}