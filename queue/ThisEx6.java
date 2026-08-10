class A
{
	void show(C t2)
	{
          System.out.println("show method");
          System.out.println("hi show "+t2);
          t2.talk();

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
	void disp(A t1)
	{
         System.out.println("disp method ");
         System.out.println("hi disp "+this);
        t1.show(this);
        
	}
	void talk()
	{
		System.out.println("talk method ");
	}
}
class ThisEx6
{
	public static void main(String arg[])
	{
	    A ob=new A();
	    B obj=new B();
	    C obj1=new C();
	    System.out.println("hi main "+obj1);
	    obj1.disp(ob);
	}
}