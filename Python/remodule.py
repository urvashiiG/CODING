import re
pattern = re.compile(r'\d+')
print(pattern.findall("Room 45, Floor 7, Building 23"))
print(pattern.search("Floor 7 is open").group())
print(pattern.match("123abc").group())