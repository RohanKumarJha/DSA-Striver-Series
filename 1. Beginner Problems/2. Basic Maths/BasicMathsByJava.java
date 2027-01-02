import java.util.*;

public class BasicMathsByJava {

  public static int countDigit(int num) {
    int digit = 0;
    num = Math.abs(num);
    while(num > 0) {
      digit += 1;
      num /= 10;
    }
    return digit;
  }

  public static int countOddDigits(int num) {
    int count = 0;
    while(num > 0) {
      if((num%10)%2!=0) count+=1;
      num /= 10;
    }
    return count;
  }

  public static int reverseNumber(int num) {
    int reverse_number = 0;
    int actual_num = num;
    num = Math.abs(num);
    while(num > 0) {
      reverse_number = reverse_number*10 + (num%10);
      num /= 10;
    }
    return actual_num < 0 ? -reverse_number : reverse_number;
  }

  public static int largestDigit(int num) {
    int largest_number = Integer.MIN_VALUE;
    num = Math.abs(num);
    while(num > 0) {
      largest_number = Math.max(largest_number,num%10);
      num /= 10;
    }
    return largest_number;
  }

  public static int factorial(int num) {
    int value = 1;
    for(int i=1; i<=num; i++) {
      value *= i;
    }
    return value;
  }

  public static int armstrong(int num) {
    int value = 0;
    while(num > 0) {
      value = value + (num%10)*(num%10)*(num%10);
      num /= 10;
    }
    return value;
  }

  public static int perfectNumber(int num) {
    int value = 0;
    for(int i=1; i<=num/2; i++) {
      if(num % i == 0) {
        value += i;
      }
    }
    return value;
  }

  public static boolean checkPrime(int num) {
    if(num <= 1) return false;
    if(num == 2) return true;
    for(int i=2; i<num; i++) {
      if(num % i == 0) return false;
    }
    return true;
  }

  public static int gcd(int num1,int num2) {
    int min_value = Math.min(num1,num2);
    int max_value = Math.max(num1,num2);
    while(max_value % min_value != 0) {
      int temp = max_value % min_value;
      max_value = min_value;
      min_value = temp;
    }
    return min_value;
  }

  public static int lcm(int num1,int num2) {
    int value = Math.min(num1,num2);
    int max_value = Math.max(num1,num2);
    while(value%num1!=0 || value%num2!=0) {
      value += 1;
    }
    return value;
  }

  public static List<Integer> findAllDivisors(int num) {
    List<Integer> list = new ArrayList<>();
    for(int i=1; i<=num; i++) {
      if(num % i == 0) {
        list.add(i);
      }
    }
    return list;
  }


  public static void main(String[] args) {
    int num = 19;

    System.out.println("The total digits of the number : "+num+" is "+countDigit(num));

    System.out.println("The total odd digits of the number : "+num+" is "+countOddDigits(num));

    System.out.println("The reverse of the number : "+num+" is "+reverseNumber(num));

    if(num < 0) {
      System.out.println(num+" is not palindromic number");
    } else if(num == reverseNumber(num)) {
      System.out.println(num+" is a palindromic number");
    } else {
      System.out.println(num+" is not a palindromic number");
    }

    System.out.println("The largest digit of number : "+num+" is "+largestDigit(num));

    if(num < 0) System.out.println("Undefined number");
    else System.out.println("The factorial of "+num+" is "+factorial(num));

    if(num < 0) System.out.println("Undefined number");
    else if(num == armstrong(num)) System.out.println(num+" is armstrong");
    else System.out.println(num+" is not armstrong");

    if(num < 0) System.out.println("Undefined number");
    else if(num == perfectNumber(num)) System.out.println(num+" is perfect number");
    else System.out.println(num+" is not perfect number");

    if(num < 0) System.out.println("Undefined number");
    else if(checkPrime(num)) System.out.println(num+" is prime number");
    else System.out.println(num+" is not prime number");

    int count = 0;
    for(int i=2; i<=num; i++) {
      if(checkPrime(i)) {
        count += 1;
      }
    }
    System.out.println("The total number of prime number is "+count);

    
    int num1 = 60;
    int num2 = 100;
    System.out.println("The gcd of "+num1+" and "+num2+" is "+gcd(num1,num2));

    num1 = 60;
    num2 = 100;
    System.out.println("The lcm of "+num1+" and "+num2+" is "+lcm(num1,num2));

    System.out.println("All the divisors of "+num1+" are "+findAllDivisors(num1));
  }
}