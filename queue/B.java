class B
{
	int x,y;
	B(int x,int y)
	{
		this();
		System.out.println("B 2 args");

		 this.x=x;
		
	}
     B(int p,int q,int r)
     {
     	this(p,q);
     	System.out.println("B 3 args");
     	y=q;
     }
     B()
     {
     	System.out.println("B 0 args");
     	x=0;
     	y=5;
     }
	public static void main(String arg[])
	{
	   B ob=new  B(10,20,30);
	   System.out.println(ob.x+" "+ob.y);
	  
	}
}