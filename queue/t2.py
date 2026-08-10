import threading
def disp():
    for i in range(5):
        print("hello")
def show():
    for i in range(5):
        print("bye")
def main():
    t1=threading.Thread(target=disp)
    t2=threading.Thread(target=show)
    t1.start()
    t2.start()
    t1.join()
    t2.join()
    for i in range(5):
        print("ok")
main()
