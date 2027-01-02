import math

class BasicMathsByPython:

    def countDigit(num) :
        digits = 0
        num = abs(num)
        while num > 0:
            digits += 1
            num //= 10
        return digits

    def countOddDigits(num) :
        count = 0
        num = abs(num)
        while num > 0:
            if (num%10)%2!=0 : count+=1
            num //= 10
        return count

    def reverseNumber(num) :
        reverse_number = 0
        actual_num = num
        num = abs(num)
        while(num > 0) :
            reverse_number = reverse_number*10 + (num%10)
            num //= 10
        return -reverse_number if actual_num<0  else reverse_number

    def largest_digit(num) :
        num = abs(num)
        largest_number = float(-math.inf)
        while num > 0 :
            largest_number = max(largest_number,num%10)
            num //= 10
        return largest_number

    def factorial(num) :
        value = 1
        for i in range(2,num+1) :
            value *= i
        return value

    def armstrong(num) :
        value = 0
        while(num > 0) :
            value += (num%10)*(num%10)*(num%10)
            num //= 10
        return value

    def perfectNumber(num) :
        value = 0
        for i in range(1,num) :
            if num%i==0 : value += i
        return value

    def checkPrimeNumber(num) :
        if num <= 1 : return False
        if num==2 : return True 
        for i in range(2,num) :
            if(num % i == 0) : return False
        return True

    def gcd(num1, num2) :
        max_value = max(num1,num2)
        min_value = min(num1,num2)
        while max_value % min_value != 0 :
            temp = max_value%min_value
            max_value = min_value
            min_value = temp
        return min_value

    def findAllDivisors(num) :
        list = []
        for i in range(1,num+1) :
            if num % i == 0 : list.append(i)
        return list


num = 11

print(f"The total digits of the number: {num} is {BasicMathsByPython.countDigit(num)}")

print(f"The total odd digits of the number: {num} is {BasicMathsByPython.countOddDigits(num)}")

print(f"The reverse of the number: {num} is {BasicMathsByPython.reverseNumber(num)}")

if num < 0 : print(f"{num} is not palindromic number")
elif(num == BasicMathsByPython.reverseNumber(num)) : print(f"{num} is palindromic numer")
else : (f"{num} is not palindromic number")

print(f"The largest digit of {num} is {BasicMathsByPython.largest_digit(num)}")

if(num < 0) : print(f"Undefined number")
else : print(f"THe factorial of {num} is {BasicMathsByPython.factorial(num)}")

if(num < 0) : print(f"Undefined number")
elif(num == BasicMathsByPython.armstrong(num)) : print(f"{num} is armstrong")
else : print(f"{num} is not armstrong")

if(num < 0) : print(f"Undefined number")
elif(num == BasicMathsByPython.perfectNumber(num)) : print(f"{num} is perfect number")
else : print(f"{num} is not perfect number")

if(num < 0) : print(f"Undefined number")
elif(BasicMathsByPython.checkPrimeNumber(num)) : print(f"{num} is prime number")
else : print(f"{num} is not prime number")

count = 0
for i in range(2,num+1) :
    if(BasicMathsByPython.checkPrimeNumber(i)) : count += 1
print(f"The total number of prime number is {count}")

num1 = 60
num2 = 100
print(f"The gcd of {num1} and {num2} is {BasicMathsByPython.gcd(num1,num2)}")

print(f"The lcm of {num1} and {num2} is {(int)((num1*num2)/BasicMathsByPython.gcd(num1,num2))}")

print(f"All the divisors of {num1} are {BasicMathsByPython.findAllDivisors(num1)}")