import java.util.*;
class Node
{
	Node prev;
	int data;
	Node next;
	Node(int data)
	{
		this.prev=null;
		this.data=data;
		this.next=null;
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
            ptr=cur;	
        }
	}
	static void fdisp()
	{
		System.out.println("elements are forward ");
		Node ptr=head;
		while(ptr!=null)
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}
	}
	static void bdisp()
	{
		System.out.println("elements are  backward");
		Node ptr=head,temp=null;
		while(ptr!=null)
		{
			temp=ptr;
			ptr=ptr.next;
		}
		while(temp!=null)
		{
			System.out.println(temp.data);
			temp=temp.prev;
		}

	}
	static void deletebeg()
	{
             if(head==null)
             {
             	System.out.println("no element ");
             	return ;
             }
             System.out.println("delete element="+head.data);
             if(head.next==null)
             {
             	head=null;
             	return;
             }
             head=head.next;
             head.prev=null;
            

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


















