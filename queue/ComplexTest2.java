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
	void add(Complex c1,Complex c2)
	{
		this.r=c1.r+c2.r;
		this.i=c1.i+c2.i;
	}
}
class ComplexTest2
{
	public static void main(String arg[])
	{
        Complex c1=new Complex(2,3);
        Complex c2=new Complex(4,5);
        Complex c3=new Complex(0,0);
         //c3=c1+c2; error  valid c++ python operator overloading  not avlabil java
       // c3.r=c1.r+c2.r; error
       // c3.i=c1.i+c2.i; error
        c3.add(c1,c2);
        c1.show();
        c2.show();
        c3.show();
       
	}
}