class ThisEx4
{
	void m1()
	{
         System.out.println("m1 method ");
	}
	ThisEx4 m2()
	{
		System.out.println("m2 method"+this);
          return this;
	}
	public static void main(String arg[])
	{
          ThisEx4 ob=new ThisEx4();
             ThisEx4 e=ob.m2();
             e.m1();
          
	}
}