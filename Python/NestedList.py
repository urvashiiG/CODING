import random
 
 
lst=[1,2,3,4]
lst1=[[1,2,3],[4,5,6],[7,8,9]]
print(lst)
print(lst1)
print(lst1[0][2])
print(lst[0])
print(lst1[1][1])
print(lst1[1])
list1=[x for x in range(3)]
print(list1)
list1=[[x for x in range (3)] for y in range(4)]
print(list1)
list1= [[x**2 for x in range(3)] for y in range(4)]
print(list1)
list1=[[random.randint(1,15) for x in range(5)] for y in range(4)]
print(list1)
l1=['a','b','c']
l2=[1,2,l1,4]
print(l2)
l2=[1,2,*l1,4]
print(l2)
s1='abc'
l2=[1,2,s1,4]
print(l2)
l2=[1,2,*s1,4]
print(l2)
l3=[x for x in s1]
print(l3)
#program to create a matrix of n* m with all values as 0
n=int(input("Enter number of rows: "))
m=int(input("Enter number of columns: "))
matrix=[[0 for x in range(m)] for y in range(n)]
print(matrix)
