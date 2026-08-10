import java.util.*;
class Node
{
	Node prev;
	int data;
	Node next;
	Node(int data)
	{
		this.prev=this;
		this.data=data;
		this.next=this;
	}
}
class SL
{
	static Node head=null;
	static void create()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter element");
		head=new Node(sc.nextInt());
		Node ptr=head,cur=null;
        char ch='y';
        while(true)
        {
        	System.out.println("to create new node press y ");
        	ch=sc.next().charAt(0);
        	if(ch!='y')
        	{
        		break;
        	}
        	System.out.println("enter element");
        	cur=new Node(sc.nextInt());
            ptr.next=cur;
            cur.prev=ptr;
            head.prev=cur;
            cur.next=head;
            ptr=cur;	
        }
	}
	static void fdisp()
	{
		if(head==null)
		{
			System.out.println("no element ");
			return ;
		}
		System.out.println("elements are forward ");
		Node ptr=head;
		do
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}while(ptr!=head);
	}
	static void bdisp()
	{
		System.out.println("elements are  backward");
		if(head==null)
		{
			System.out.println("no element ");
			return ;
		}
		Node ptr=head.prev;
		do
		{
			System.out.println(ptr.data);
			ptr=ptr.prev;
		}while(ptr!=head.prev);

	}
	static void deletebeg()
	{
            
             if(head==null)
             {
             	System.out.println("no element ");
             	return ;
             }
             System.out.println("delete element="+head.data);
             if(head.next==head)
             {
             	
             	head=null;
             	return ;
             }
             head.prev.next=head.next;
             head.next.prev=head.prev;
             head=head.next;
            
	}
}
class DeleteBeging
{
	public static void main(String arg[])
	{
		SL.create();
		SL.fdisp();
		SL.bdisp();
		SL.deletebeg();
		SL.fdisp();
		SL.bdisp();
	}
}


















