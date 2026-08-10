class Student:
    college = "SOA University"   # Class Variable

s1 = Student()
s2 = Student()
print(s1.__dict__)
print(s2.__dict__)
print(s1.college)
print(s2.college)
print(Student.college)
print(Student.__dict__)


o/p:
{}
{}
SOA University
SOA University
SOA University
{'__module__': '__main__', '__firstlineno__': 1, 'college': 'SOA University', '__static_attributes__': (), '__dict__': <attribute '__dict__' of 'Student' objects>, '__weakref__': <attribute '__weakref__' of 'Student' objects>, '__doc__': None}
[Finished in 92ms]