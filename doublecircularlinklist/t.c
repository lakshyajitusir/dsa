
#include<stdio.h>
void  main()
{
   int i=1;
	printf("A");
	for(i=1;i<=5;i++)
	{
	  printf("B");
	  
	  if(i>=4)
	  {
	     continue;
	  }
	  printf("C");
	 
	}
	printf("D");
	printf("%d",i);
}
