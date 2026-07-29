my_list=[10, 20, 30, 40, 50]

try:
    index = int(input("Enter an index (0 to 4):"))
    print("Enter at index", index, "is", my_list[index])
except IndexError:
    print("Error: Index out of range! Please enter a value between 0 and 4.")
except ValueError:
    print("Error: Please enter a valid integer:")