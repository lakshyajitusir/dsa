class Node
{
	int data;
	Node next;
}
class Node3
{
	public static void main(String arg[])
	{
		Node f=new Node();
		Node s=new Node();
		Node t=new Node();
		f.data=10;
		f.next=s;
		s.data=20;
		s.next=t;
		t.data=30;
		t.next=null;
		System.out.println("elements are ");
		Node ptr=f;
		while(ptr!=null)
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}

	}
}