import java.util.*;
class Node
{
	int data;
	Node next;
	Node(int data)
	{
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
            cur.next=head;
            ptr=cur;	
        }
	}
	static void disp()
	{
		System.out.println("elements are ");
		Node ptr=head;
		do
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}while(ptr!=head);
	}
	static void insertend(int ele)
	{

          Node  cur=new Node(ele);
          if(head==null)
          {
          	head=cur;
          	return ;
          }
          Node ptr=head;
          while(ptr.next!=head)
          {
          	ptr=ptr.next;
          }
          ptr.next=cur;
          cur.next=head;
  
	}


}
class InsertEnding
{
	public static void main(String arg[])
	{
		
		SL.create();
		SL.disp();
		SL.insertend(5);
		SL.disp();		

	}
}




















