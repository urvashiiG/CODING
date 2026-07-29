try:
    num = int(input("Enter a number: "))
    if num%2==0:
        print("The number is Even.")
    else:
        print("The number is odd.")
except ValueError:
    print("Invalid input! Please enter a valid integer.")
finally:
    print("Program Finished")