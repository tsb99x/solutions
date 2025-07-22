from functools import reduce
import operator

def fibonacci(limit: int):
        a, b = 1, 2
        while a < limit:
                yield a
                a, b = b, a + b

def is_even(x: int):
        return x % 2 == 0

even_fibonacci_terms = filter(is_even, fibonacci(4_000_000))
res = reduce(operator.add, even_fibonacci_terms)

print(res) # 4613732
