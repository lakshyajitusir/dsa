class Complex
{
	private int r,i;
	Complex(int r,int i)
	{
		this.r=r;
		this.i=i;
	}
	void show()
	{
		System.out.println(r+"+"+i+"i");
	}
	Complex add(Complex c2)
	{
		Complex c3=new Complex(0,0);
		 c3.r=this.r+c2.r;
		 c3.i=this.i+c2.i;
		 return c3;


	}
}
class ComplexTest3
{
	public static void main(String arg[])
	{
        Complex c1=new Complex(2,3);
        Complex c2=new Complex(4,5);
        Complex c3=c1.add(c2);
      
        c1.show();
        c2.show();
        c3.show();
       
	}
}