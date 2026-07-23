d={'CS101': 'CPP', 'CS102': 'Java', 'CS103': 'Python'}
d1={101: 11, 102: 102, 103: 103}
print(len(d))
print(max(d))
print(min(d))
print(sorted(d))
print(sorted(d.items()))
print(sum(d1))
print(sum(d1.values()))
d2={": 'CPP','CS102':'DSA','CS103':'Python'"}
print('aNY', any(d2))
print(all(d2))
print(reversed(d))
(print(list(reversed(d))))
for key in reversed(d1):
    print(key, ":", d1[key])
for k, v in reversed(d.items()):
    print(k,v)

  