class Test:
	def __init__(self,):
		print("constrcutor")
	def show(self):
		print("show instance/object method")
	@classmethod
	def look(cls):
		print("class method ")
	@staticmethod
	def disp():
		print("static disp method")
Test.look()
#Test.show()   object requried
t=Test()
t.show()
Test.disp()



