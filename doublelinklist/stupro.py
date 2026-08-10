class Student:
    def __init__(self, roll, name, marks):
        self.roll = roll
        self.name = name
        self.marks = marks

    def display(self):
        print("Roll :", self.roll)
        print("Name :", self.name)
        print("Marks:", self.marks)
        print("----------------------")
students = []

# Create
def add_student():
    roll = int(input("Enter Roll No: "))
    name = input("Enter Name: ")
    marks = float(input("Enter Marks: "))

    s = Student(roll, name, marks)
    students.append(s)
    print("Student Added Successfully.\n")

# Read
def view_students():
    if len(students) == 0:
        print("No Student Found.\n")
    else:
        print("\nStudent List")
        print("============")
        for s in students:
            s.display()


# Update
def update_student():
    roll = int(input("Enter Roll No to Update: "))
    for s in students:
        if s.roll == roll:
            s.name = input("Enter New Name: ")
            s.marks = float(input("Enter New Marks: "))
            print("Student Updated Successfully.\n")
            return
    print("Student Not Found.\n")


# Delete
def delete_student():
    roll = int(input("Enter Roll No to Delete: "))
    for s in students:
        if s.roll == roll:
            students.remove(s)
            print("Student Deleted Successfully.\n")
            return
    print("Student Not Found.\n")


# Search
def search_student():
    roll = int(input("Enter Roll No to Search: "))
    for s in students:
        if s.roll == roll:
            print("\nStudent Found")
            print("=============")
            s.display()
            return
    print("Student Not Found.\n")


# Menu  driver    excution start
while True:
    print("\n===== Student Management System =====")
    print("1. Add Student")
    print("2. View Students")
    print("3. Search Student")
    print("4. Update Student")
    print("5. Delete Student")
    print("6. Exit")

    choice = int(input("Enter Choice: "))

    if choice == 1:
        add_student()
    elif choice == 2:
        view_students()
    elif choice == 3:
        search_student()
    elif choice == 4:
        update_student()
    elif choice == 5:
        delete_student()
    elif choice == 6:
        print("Thank You...")
        break
    else:
        print("Invalid Choice")


o/p:

C:\Users\LENOVO\OneDrive\Desktop\dsa\doublelinklist>py stupro.py

===== Student Management System =====
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter Choice: 2
No Student Found.


===== Student Management System =====
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter Choice: 3
Enter Roll No to Search: 2
Student Not Found.


===== Student Management System =====
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter Choice: 1
Enter Roll No: 1
Enter Name: a
Enter Marks: 90
Student Added Successfully.


===== Student Management System =====
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter Choice: 1
Enter Roll No: 2
Enter Name: b
Enter Marks: 80
Student Added Successfully.


===== Student Management System =====
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter Choice: 1
Enter Roll No: 3
Enter Name: c
Enter Marks: 70
Student Added Successfully.


===== Student Management System =====
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter Choice: 2

Student List
============
Roll : 1
Name : a
Marks: 90.0
----------------------
Roll : 2
Name : b
Marks: 80.0
----------------------
Roll : 3
Name : c
Marks: 70.0
----------------------

===== Student Management System =====
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter Choice: 3
Enter Roll No to Search: 2

Student Found
=============
Roll : 2
Name : b
Marks: 80.0
----------------------

===== Student Management System =====
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter Choice: 3
Enter Roll No to Search: 4
Student Not Found.


===== Student Management System =====
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter Choice: 2

Student List
============
Roll : 1
Name : a
Marks: 90.0
----------------------
Roll : 2
Name : b
Marks: 80.0
----------------------
Roll : 3
Name : c
Marks: 70.0
----------------------

===== Student Management System =====
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter Choice: 5
Enter Roll No to Delete: 2
Student Deleted Successfully.


===== Student Management System =====
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter Choice: 2

Student List
============
Roll : 1
Name : a
Marks: 90.0
----------------------
Roll : 3
Name : c
Marks: 70.0
----------------------

===== Student Management System =====
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter Choice: 7
Invalid Choice

===== Student Management System =====
1. Add Student
2. View Students
3. Search Student
4. Update Student
5. Delete Student
6. Exit
Enter Choice: 6
Thank You...