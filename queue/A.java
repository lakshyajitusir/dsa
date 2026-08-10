class A
{
	int x,y;
	A()
	{
		 x=10;
	     y=20;
	}
     
	public static void main(String arg[])
	{
	   A ob=new  A();
      

	   System.out.println(ob.x+" "+ob.y);

	   A obj=new A();
	    System.out.println(obj.x+" "+obj.y);
	}
}