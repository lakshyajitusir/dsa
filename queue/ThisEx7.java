class A
{
	void show(C t2)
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
	C disp(B t1)
	{
         System.out.println("disp method ");
         t1.look();
         return this;
        
	}
	void talk()
	{
		System.out.println("talk method ");
	}
}
class ThisEx7
{
	public static void main(String arg[])
	{
	    A ob=new A();
	    B obj=new B();
	    C obj1=new C();
	    C obj2=obj1.disp(obj);
	    obj2.talk();
	}
}