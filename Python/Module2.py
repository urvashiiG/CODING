import Module 
Module.my_var
Module.my_func()
print(dir(Module))

from Calculator import *
print(add(a=10, b=5))
print(sub(a=10, b=3))
print(area_circle(7))
from calculator import arithmetic, geometry
print(arithmetic.add(a=10, b=5))
print(arithmetic.sub(a=10, b=3))
print(geometry.area_circle(7))