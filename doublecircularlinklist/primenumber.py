# WAP to whether it is a prime number or not 

print ("Enter any number")
num=int(input())
c=0
for i in range (2,num):
	if ((num/2)%i==0):
		c=c+1
if (c==0):
	print ("Prime number-",num)
else:
	print ("Not a prime number")





