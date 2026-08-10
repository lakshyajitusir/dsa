import threading

class MyThread(threading.Thread):
    def __init__(self, n):
        super().__init__(name=n)

    def run(self):
        print(self.name)

t1 = MyThread("Java")
t2 = MyThread("Python")

t1.start()
t2.start()