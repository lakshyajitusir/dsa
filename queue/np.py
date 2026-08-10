from tkinter import *
from tkinter import filedialog, messagebox

# Functions
def new_file():
    text.delete(1.0, END)
    root.title("Untitled - My Notepad")

def open_file():
    file = filedialog.askopenfilename(
        filetypes=[("Text Files", "*.txt"), ("All Files", "*.*")]
    )
    if file:
        root.title(file)
        text.delete(1.0, END)
        with open(file, "r") as f:
            text.insert(END, f.read())

def save_file():
    file = filedialog.asksaveasfilename(
        defaultextension=".txt",
        filetypes=[("Text Files", "*.txt")]
    )
    if file:
        with open(file, "w") as f:
            f.write(text.get(1.0, END))
        messagebox.showinfo("Saved", "File Saved Successfully")

def cut():
    text.event_generate("<<Cut>>")

def copy():
    text.event_generate("<<Copy>>")

def paste():
    text.event_generate("<<Paste>>")

def exit_app():
    root.destroy()

# Main Window
root = Tk()
root.title("My Notepad")
root.geometry("700x500")

# Menu Bar
menubar = Menu(root)

# File Menu
filemenu = Menu(menubar, tearoff=0)
filemenu.add_command(label="New", command=new_file)
filemenu.add_command(label="Open", command=open_file)
filemenu.add_command(label="Save", command=save_file)
filemenu.add_separator()
filemenu.add_command(label="Exit", command=exit_app)
menubar.add_cascade(label="File", menu=filemenu)

# Edit Menu
editmenu = Menu(menubar, tearoff=0)
editmenu.add_command(label="Cut", command=cut)
editmenu.add_command(label="Copy", command=copy)
editmenu.add_command(label="Paste", command=paste)
menubar.add_cascade(label="Edit", menu=editmenu)

root.config(menu=menubar)

# Text Area
scroll = Scrollbar(root)
scroll.pack(side=RIGHT, fill=Y)

text = Text(root, font=("Arial", 14), yscrollcommand=scroll.set)
text.pack(fill=BOTH, expand=True)

scroll.config(command=text.yview)

root.mainloop()