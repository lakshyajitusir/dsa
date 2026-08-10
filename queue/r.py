import re

mobile = "9876543210"

if re.fullmatch(r"[6-9][0-9]{8}", mobile):
    print("Valid Mobile")
else:
    print("Invalid Mobile")