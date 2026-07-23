l1=[1,2,3,4,5]
len1=len(l1)
i=0
while i<len1:
    print(l1[i])
    i+=1
for i in l1:
     print(i)
for i in range(len(l1)):
    print(l1[i])
l2=['cat', 'mat', 'rat', 'map']
len2=len(l2)
i=0
while i<len2:
    print(l2[i], 'at index', i)
    i+=1
l4=[10,20,40,50,60]
l4[3]=100
print(l4)
l4[3:4]=[100,200,300]
print('l4',l4)
l4[2:5]=[100,200,300]
print('new l4',l4)
l4[4]=[]
print('new l4',l4)
l4[4]=[' ']
print('new l4',l4)