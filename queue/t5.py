import threading

class MyThread1(threading.Thread):
    def run(self):
        for i in range(5):
            print(self.name, ":", "hello")

t1 = MyThread1()
t2 = MyThread1()
#t1.name="ram"
#t2.name="sita"
t1.start()
t2.start()

t1.join()
t2.join()

print("Program End")