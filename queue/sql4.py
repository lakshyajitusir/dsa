import sqlite3

con = sqlite3.connect("student.db")
cur = con.cursor()

students = [
    (2,'Amit',90),
    (3,'Priya',88),
    (4,'Anjali',95)
]

cur.executemany("INSERT INTO student VALUES(?,?,?)", students)

con.commit()

print("Records Inserted")

con.close()