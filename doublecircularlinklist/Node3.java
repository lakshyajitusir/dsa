class Node
{
	Node prev;
	int data;
	Node next;
	Node()
	{

	}
	Node(int ele)
	{
		this.prev=this;
		this.next=this;
	}
}
class Node3
{
	public static void main(String arg[])
	{
		Node f=new Node();
		Node s=new Node();
		Node t=new Node();
		f.prev=t;
		f.data=10;
		f.next=s;
		s.prev=f;
		s.data=20;
		s.next=t;
		t.prev=s;
		t.data=30;
		t.next=f;
		System.out.println("elements are forward");
		Node ptr=f;
		do
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}while(ptr.next!=f);
        System.out.println(ptr.data+"\nelements are backward");
       ptr=f.prev;
		do
		{
			System.out.println(ptr.data);
			ptr=ptr.prev;
		}while(ptr!=f.prev);
	}
}