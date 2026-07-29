a=()
b=(10,)
c=('Sanjay', 25, 34555.50)
print(type(c))
d=(10,20,30,40)
c='Sanjay', 25, 34555.50
print(c)
print(type(c))
tpl1=(10,)*5
tpl2=(10)*5
msg=('Handle', 'Exceptions', 'Like', 'a', 'boss')
print(msg[1],msg[3])
emp= ('Sanjay', 23, 23000, 1760, 2040)
print(emp[1:3])
print(emp[3:])
print(emp[:3])
tpl = (10,20,30,40,50)
i = 0
while i< len(tpl):
 print(tpl[i])
i+=1
for n in tpl:
    print(n)
for index, n in enumerate(tpl):
    print(index, n)