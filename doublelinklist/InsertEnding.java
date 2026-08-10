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
	static void insertend(int ele)
	{
             Node cur=new Node(ele);
             if(head==null)
             {
             	head=cur;
             	return ;
             }
             Node ptr=head;
             while(ptr.next!=null)
             {
             	ptr=ptr.next;
             }
             ptr.next=cur;
             cur.prev=ptr;
            

	}
}
class InsertEnding
{
	public static void main(String arg[])
	{
		
		SL.create();
		SL.fdisp();
		SL.bdisp();
		SL.insertend(5);
		SL.fdisp();
		SL.bdisp();

	}
}


















