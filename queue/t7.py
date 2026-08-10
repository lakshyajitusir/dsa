import threading
def background():
    while True:
        print("Running in background")

t = threading.Thread(target=background, daemon=True)
t.start()
print("end main part")