import threading
import time
lock = threading.Lock()
def display(name):
    lock.acquire()

    for i in range(5):
        print(name)
        time.sleep(1)

    lock.release()

t1 = threading.Thread(target=display, args=("Java",))
t2 = threading.Thread(target=display, args=("Python",))

t1.start()
t2.start()

t1.join()
t2.join()

print("Program End")