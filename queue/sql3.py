import sqlite3

con = sqlite3.connect("student.db")
cur = con.cursor()

cur.execute("INSERT INTO student VALUES(1,'Rahul',85)")

con.commit()

print("Record Inserted")

con.close()