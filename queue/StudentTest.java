class Student
{
	private String name;
	private int rollno;
	private double mark;
	Student(String name,int rollno,double mark)
	{
		this.name=name;
		this.rollno=rollno;
		this.mark=mark;
	}
	void update(String name,int rollno,double mark)
	{
		this.name=name;
		this.rollno=rollno;
		this.mark=mark;
	}
    
	void show()
	{
		System.out.println("my name="+name);
		System.out.println("my rollno="+this.rollno);
		System.out.println("my mark="+mark);
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public void setRollno(int rollno)
	{
		this.rollno=rollno;
	}
	public void setMark(double mark)
	{
		this.mark=mark;
	}
	public String getName()
	{
		return this.name;
	}
	public int getRollno()
	{
		return this.rollno;
	}
	public double getMark()
	{
		return this.mark;
	}
}
class StudentTest
{
	public static void main(String arg[])
	{
          Student s=new Student("muna",1,90.50);
          s.show();
          s.update("muna das",2,80.50);
          s.show();
          s.setName("muna kumar das");
          System.out.println("my name="+s.getName());
          System.out.println("my rollno="+s.getRollno());
          System.out.println("my mark="+s.getMark());
	}
}