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
class Noden
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		Node head=null,ptr=null,cur=null;
		System.out.println("enter element");
		head=new Node(sc.nextInt());
		ptr=head;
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
            ptr=cur;	
        }
		System.out.println("elements are ");
		ptr=head;
		while(ptr!=null)
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}

	}
}