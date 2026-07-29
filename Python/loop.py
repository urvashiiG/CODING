fruit = ["apple", "orange", "pear", "grapes"]
f_len = len(fruit)
i = 0

while i < f_len:
    if fruit[i] == "orange":
        print("Found orange!")
        break   # stop loop when found
    i += 1
else:
    print("Orange not Found")
