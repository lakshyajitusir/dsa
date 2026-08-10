
class A
{
	int x=10;
	static void update()
	{
       System.out.println("bye"+this);//5000
       
		x=x*2; //this.x=this.x*2;
		x=x+3; //this.x=this.x+3;
	}
    
	public static void main(String arg[])
	{
		A ob=new A();
		System.out.println("hi"+ob);//5000
         ob.update();
		System.out.println(ob.x); 
		A obj=new A();
		System.out.println("hi "+obj);//5000
		obj.update();

	}
}

