from functools import reduce
from operator import add

mult_of_3 = set(range(3, 1000, 3))
mult_of_5 = set(range(5, 1000, 5))

res = reduce(add, mult_of_3 | mult_of_5)

print(res)  # 233168
