from tkinter import *
import math

# Function to insert value
def click(value):
    e.insert(END, value)

# Function to calculate result
def calculate():
    try:
        exp = e.get()
        result = eval(exp)
        e.delete(0, END)
        e.insert(0, result)
    except:
        e.delete(0, END)
        e.insert(0, "Error")

# Clear
def clear():
    e.delete(0, END)

# Square
def square():
    try:
        num = float(e.get())
        e.delete(0, END)
        e.insert(0, num ** 2)
    except:
        e.insert(0, "Error")

# Square Root
def sqrt():
    try:
        num = float(e.get())
        e.delete(0, END)
        e.insert(0, math.sqrt(num))
    except:
        e.insert(0, "Error")

# Sin
def sin():
    try:
        num = float(e.get())
        e.delete(0, END)
        e.insert(0, math.sin(math.radians(num)))
    except:
        e.insert(0, "Error")

# Cos
def cos():
    try:
        num = float(e.get())
        e.delete(0, END)
        e.insert(0, math.cos(math.radians(num)))
    except:
        e.insert(0, "Error")

# Tan
def tan():
    try:
        num = float(e.get())
        e.delete(0, END)
        e.insert(0, math.tan(math.radians(num)))
    except:
        e.insert(0, "Error")

# Log base 10
def log():
    try:
        num = float(e.get())
        e.delete(0, END)
        e.insert(0, math.log10(num))
    except:
        e.insert(0, "Error")

# Natural Log
def ln():
    try:
        num = float(e.get())
        e.delete(0, END)
        e.insert(0, math.log(num))
    except:
        e.insert(0, "Error")

# Window
root = Tk()
root.title("Scientific Calculator")
root.geometry("420x500")

e = Entry(root, font=("Arial",20), bd=10, justify="right")
e.grid(row=0, column=0, columnspan=5)

# Number Buttons
Button(root,text='7',width=6,height=2,command=lambda:click('7')).grid(row=1,column=0)
Button(root,text='8',width=6,height=2,command=lambda:click('8')).grid(row=1,column=1)
Button(root,text='9',width=6,height=2,command=lambda:click('9')).grid(row=1,column=2)
Button(root,text='/',width=6,height=2,command=lambda:click('/')).grid(row=1,column=3)
Button(root,text='√',width=6,height=2,command=sqrt).grid(row=1,column=4)

Button(root,text='4',width=6,height=2,command=lambda:click('4')).grid(row=2,column=0)
Button(root,text='5',width=6,height=2,command=lambda:click('5')).grid(row=2,column=1)
Button(root,text='6',width=6,height=2,command=lambda:click('6')).grid(row=2,column=2)
Button(root,text='*',width=6,height=2,command=lambda:click('*')).grid(row=2,column=3)
Button(root,text='x²',width=6,height=2,command=square).grid(row=2,column=4)

Button(root,text='1',width=6,height=2,command=lambda:click('1')).grid(row=3,column=0)
Button(root,text='2',width=6,height=2,command=lambda:click('2')).grid(row=3,column=1)
Button(root,text='3',width=6,height=2,command=lambda:click('3')).grid(row=3,column=2)
Button(root,text='-',width=6,height=2,command=lambda:click('-')).grid(row=3,column=3)
Button(root,text='sin',width=6,height=2,command=sin).grid(row=3,column=4)

Button(root,text='0',width=6,height=2,command=lambda:click('0')).grid(row=4,column=0)
Button(root,text='.',width=6,height=2,command=lambda:click('.')).grid(row=4,column=1)
Button(root,text='=',width=6,height=2,command=calculate).grid(row=4,column=2)
Button(root,text='+',width=6,height=2,command=lambda:click('+')).grid(row=4,column=3)
Button(root,text='cos',width=6,height=2,command=cos).grid(row=4,column=4)

Button(root,text='tan',width=6,height=2,command=tan).grid(row=5,column=0)
Button(root,text='log',width=6,height=2,command=log).grid(row=5,column=1)
Button(root,text='ln',width=6,height=2,command=ln).grid(row=5,column=2)
Button(root,text='π',width=6,height=2,command=lambda:(e.delete(0,END),e.insert(0,math.pi))).grid(row=5,column=3)
Button(root,text='e',width=6,height=2,command=lambda:(e.delete(0,END),e.insert(0,math.e))).grid(row=5,column=4)

Button(root,text='C',width=32,height=2,command=clear).grid(row=6,column=0,columnspan=5)

root.mainloop()