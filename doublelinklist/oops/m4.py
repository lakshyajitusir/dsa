class Test:
	z=5 #class variable
	def __init__(self,c):    #c local or formal variable
		self.a=10#local variable
		self.b=20 #instance variable
		Test.zz=30
	def show(self):
		self.d=50
	@classmethod
	def look(cls):
		cls.u=100
t=Test(5)
t.c=40
t.show()
print(t.__dict__)
t1=Test(8)
t1.show()
print(t1.__dict__)
Test.zzz=90
Test.look()
print(Test.__dict__)
