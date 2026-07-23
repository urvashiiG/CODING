#Basic operations on Dictionary
k={'a':1,'b':2,'c':3}
k['d']=4
v=k.keys()
for k,v in k.items():
    print(k,v)
    print(k)
d1={'a':'Apple','b':'Ball','c':'Cat'}
print(d1)
d1['a']='Ant'
d1['c']='cat'
d1['b']='bat'
print(d1)
d2={1:'One',2:'Two',3:'Three'}
combined={**d1,**d2}
combinedkeys={*d1,*d2}
print(combined)
print('conversion',list(d1.keys()))
print(type(d1.keys()))
print('conversion',list(d1.values()))
print(d1.items())