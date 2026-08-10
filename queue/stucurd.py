from tkinter import *
from tkinter import messagebox
import sqlite3
# ---------------- Database -----------------

con = sqlite3.connect("student.db")
cur = con.cursor()

cur.execute("""
CREATE TABLE IF NOT EXISTS student(
id INTEGER PRIMARY KEY,
name TEXT,
marks REAL)
""")
con.commit()

# ---------------- Functions -----------------

def insert():
    if txtid.get()=="" or txtname.get()=="" or txtmarks.get()=="":
        messagebox.showerror("Error","All Fields Required")
        return

    try:
        cur.execute("INSERT INTO student VALUES(?,?,?)",
                    (txtid.get(),txtname.get(),txtmarks.get()))
        con.commit()
        messagebox.showinfo("Success","Record Inserted")
        display()
        clear()
    except:
        messagebox.showerror("Error","ID Already Exists")


def display():
    listbox.delete(0,END)

    cur.execute("SELECT * FROM student")
    rows=cur.fetchall()

    for row in rows:
        listbox.insert(END,row)


def search():
    listbox.delete(0,END)

    cur.execute("SELECT * FROM student WHERE id=?",(txtid.get(),))

    row=cur.fetchone()

    if row:
        listbox.insert(END,row)
    else:
        messagebox.showinfo("Search","Record Not Found")


def update():
    cur.execute("UPDATE student SET name=?,marks=? WHERE id=?",
                (txtname.get(),txtmarks.get(),txtid.get()))

    con.commit()

    messagebox.showinfo("Success","Record Updated")
    display()


def delete():
    cur.execute("DELETE FROM student WHERE id=?",(txtid.get(),))

    con.commit()

    messagebox.showinfo("Success","Record Deleted")
    display()
    clear()


def clear():
    txtid.delete(0,END)
    txtname.delete(0,END)
    txtmarks.delete(0,END)

# ---------------- GUI -----------------

root=Tk()
root.title("Student Management System")
root.geometry("650x500")

Label(root,text="Student CRUD using Tkinter + SQLite",
      font=("Arial",18,"bold")).pack(pady=10)

frame=Frame(root)
frame.pack()

Label(frame,text="ID",font=("Arial",12)).grid(row=0,column=0,padx=10,pady=5)

txtid=Entry(frame,font=("Arial",12))
txtid.grid(row=0,column=1)

Label(frame,text="Name",font=("Arial",12)).grid(row=1,column=0,padx=10,pady=5)

txtname=Entry(frame,font=("Arial",12))
txtname.grid(row=1,column=1)

Label(frame,text="Marks",font=("Arial",12)).grid(row=2,column=0,padx=10,pady=5)

txtmarks=Entry(frame,font=("Arial",12))
txtmarks.grid(row=2,column=1)

# Buttons

btnframe=Frame(root)
btnframe.pack(pady=15)

Button(btnframe,text="Insert",width=10,bg="green",
       fg="white",command=insert).grid(row=0,column=0,padx=5)

Button(btnframe,text="Display",width=10,bg="blue",
       fg="white",command=display).grid(row=0,column=1,padx=5)

Button(btnframe,text="Search",width=10,bg="orange",
       command=search).grid(row=0,column=2,padx=5)

Button(btnframe,text="Update",width=10,bg="purple",
       fg="white",command=update).grid(row=0,column=3,padx=5)

Button(btnframe,text="Delete",width=10,bg="red",
       fg="white",command=delete).grid(row=0,column=4,padx=5)

Button(btnframe,text="Clear",width=10,
       command=clear).grid(row=0,column=5,padx=5)

# Listbox

listbox=Listbox(root,width=70,height=12,font=("Courier",11))
listbox.pack(pady=10)

display()

root.mainloop()

con.close()


