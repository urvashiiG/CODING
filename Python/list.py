#Print the list of squares without list comprehension
numbers = list(range(1, 11))
squares = []
for n in numbers:
    squares.append(n**2)
print(squares)

#Print the list of squares with list comprehension
l2=[x**2 for x in range(1, 11)]
print(l2)
#Print the list with list of original and square values under another list with list comprehension
l3=[[x,x**2 ] for x in range(1, 11)]
print(l3)
#Print the list of absolute values with list comprehension
l5=[1,-3,5,-8,-7]
l6=[abs(x) for x in l5]
print(l6)