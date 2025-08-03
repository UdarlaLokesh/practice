def is_prime(n, i=2):
    # Base case: 1 is not prime, 2 is prime
    if n <= 2:
        return n == 2
    # If divisible by i, not prime
    if n % i == 0:
        return False
    # If i*i > n, then n is prime
    if i * i > n:
        return True
    # Recursive call
    return is_prime(n, i + 1)

# Example usage
num = 29
if is_prime(num):
    print(f"{num} is a Prime Number")
else:
    print(f"{num} is Not a Prime Number")
