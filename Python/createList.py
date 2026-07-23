#Create a list of numbers from 1 to 20 and append only the even numbers to a new list and print the new list.
List1=[i for i in range(1,21)]
List2=[]
for i in List1:
    if i%2==0:
        List2.append(i)
print(List2)

#Create a list of colors: ["Red", "Blue"]. Append "Green" to the list. print the list.
List3 =["Red", "Blue"]
List3.append("Green")
print(List3)

#Create a list[1,3,5,7]. Insert 9 at index 2. Print the updated list.
L4=[1,3,5,7]
L4.insert(2,9)
print(L4)