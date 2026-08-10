class A
{
	void show()
	{
          System.out.println("show method");
	}
}
class B
{
	void look()
	{
	     System.out.println("look method");
	}
}
class C
{
	void disp(A t1,B t2)
	{
         System.out.println("disp method ");
        this.talk();
        t1.show();
        t2.look();
	}
	void talk()
	{
		System.out.println("talk method ");
	}
}
class ThisEx5
{
	public static void main(String arg[])
	{
	    A ob=new A();
	    B obj=new B();
	    C obj1=new C();
	    obj1.disp(ob,obj);
	}
}