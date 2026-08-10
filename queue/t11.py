import threading
import time

class Bank:
    def __init__(self):
        self.balance = 1000
        self.lock = threading.Lock()

    def withdraw(self):
        with self.lock:
            print("Withdraw Thread Started")

            temp = self.balance
            time.sleep(2)
            temp = temp - 500
            self.balance = temp

            print("Withdraw Completed")
            print("Balance =", self.balance)

    def deposit(self):
        with self.lock:
            print("Deposit Thread Started")

            temp = self.balance
            time.sleep(2)
            temp = temp + 1000
            self.balance = temp

            print("Deposit Completed")
            print("Balance =", self.balance)

obj = Bank()

t1 = threading.Thread(target=obj.withdraw)
t2 = threading.Thread(target=obj.deposit)

t1.start()
t2.start()

t1.join()
t2.join()

print("Final Balance =", obj.balance)