from tkinter import *
# Function to add two numbers
def addx():
    num1 = int(e1.get())
    num2 = int(e2.get())
    result = num1 + num2
    e3.delete(0, END)      # Clear previous result
    e3.insert(0, result)   # Display new result
# Create window
root = Tk()
root.title("Addition Program")
root.geometry("300x200")
# Labels
Label(root, text="First Number").grid(row=0, column=0)
Label(root, text="Second Number").grid(row=1, column=0)
Label(root, text="Result").grid(row=2, column=0)
# Entry fields
e1 = Entry(root)
e2 = Entry(root)
e3 = Entry(root)
e1.grid(row=0, column=1)
e2.grid(row=1, column=1)
e3.grid(row=2, column=1)

# Button
Button(root, text="Add", command=addx).grid(row=3, column=1)

root.mainloop()