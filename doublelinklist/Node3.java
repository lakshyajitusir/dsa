class Node
{
	Node prev;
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
		f.prev=null;
		f.data=10;
		f.next=s;
		s.prev=f;
		s.data=20;
		s.next=t;
		t.prev=s;
		t.data=30;
		t.next=null;
		System.out.println("elements are forward");
		Node ptr=f;
		while(ptr.next!=null)
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}
        System.out.println(ptr.data+"\nelements are backward");
		while(ptr!=null)
		{
			System.out.println(ptr.data);
			ptr=ptr.prev;
		}
	}
}