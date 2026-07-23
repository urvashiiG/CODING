#WAP check if both numbers are greater than 10
a=int(input())
b=int(input())
if(a>10 and b>10):
    print("Both numbers are greater than 10")
elif(a>10):
    print(a,"is greater than 10")
elif(b>10):
    print(b,"is greater than 10")
else:
    print("Both numbers are not greater than 10")