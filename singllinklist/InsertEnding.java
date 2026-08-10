import java.util.*;
class Node
{
	int data;
	Node next;
	Node(int data)
	{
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
            ptr=cur;	
        }
	}
	static void disp()
	{
		System.out.println("elements are ");
		Node ptr=head;
		while(ptr!=null)
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}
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
          while(ptr.next!=null)
          {
          	ptr=ptr.next;
          }
          ptr.next=cur;
  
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




















