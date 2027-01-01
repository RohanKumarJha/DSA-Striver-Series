class PatternByPython :

  def pattern1(row) :
    for i in range(0,row) :
      for j in range(0,row) :
        print("*",end="")
      print()

  def pattern2(row) :
    for i in range(0,row) :
      for j in range(0,i+1) :
        print("*",end="")
      print()

  def pattern3(row) :
    for i in range(0,row) :
      count = 1
      for j in range(0,i+1) :
        print(count,end="")
        count += 1
      print()

  def pattern4(row) :
    count = 1
    for i in range(0,row) :
      for j in range(0,i+1) :
        print(count,end="")
      count += 1
      print()

  def pattern5(row) :
    for i in range(0,row) :
      for j in range(0,row-i) :
        print("*",end="")
      print()

  def pattern6(row) :
      for i in range(0,row) :
        count = 1
        for j in range(0,row-i) :
          print(count,end="")
          count += 1
        print()

  def pattern7(row) :
    for i in range(0,row) :
      for j in range(row-i-1) :
        print(" ",end="")
      for j in range(2*i+1) :
        print("*",end="")
      print()

  def pattern8(row) :
    for i in range(0,row) :
      for j in range(0,i) :
        print(" ",end="")
      for j in range(2*(row-i)-1) :
        print("*",end="")
      print()

  def pattern9(row) :
    PatternByPython.pattern7(row)
    PatternByPython.pattern8(row)

  def pattern10(row) :
    PatternByPython.pattern2(row)
    PatternByPython.pattern5(row-1)

  def pattern11(row) :
    for i in range(0,row) :
      num = 1 if i%2==0 else 0
      for j in range(0,i+1) :
        print(num,end="")
        num = 1 if num==0 else 1
      print()

  def pattern12(row) :
    for i in range(0,row) :
      num = 1
      for j in range(i+1) :
        print(num,end="")
        num += 1
      for j in range(2*(row-i-1)) :
        print(" ",end="")
      num = i+1
      for j in range(i+1) :
        print(num,end="")
        num -= 1
      print()

  def pattern13(row) :
    num = 1
    for i in range(row) :
      for j in range(i+1) :
        print(num,end=" ")
        num += 1
      print()

  def pattern14(row) :
    for i in range(row) :
      ch = ord('A')
      for j in range(i+1) :
        print(chr(ch),end=" ")
        ch += 1
      print()

  def pattern15(row) :
    for i in range(row) :
      ch = ord('A')
      for j in range(row-i) :
        print(chr(ch),end=" ")
        ch += 1
      print()

  def pattern16(row) :
    ch = ord('A')
    for i in range(row) :
      for j in range(i+1) :
        print(chr(ch),end=" ")
      ch += 1
      print()

  def pattern17(row):
    for i in range(row):
      for j in range(row - i - 1):
          print(" ", end="")
      for j in range(i + 1):
          print(chr(65 + j), end="")
      for j in range(i - 1, -1, -1):
          print(chr(65 + j), end="")
      print()

  def pattern18(row) :
    for i in range(row) :
      ch = ord(65+row-i-1)
      for j in range(i+1) :
        print(ch,end=" ")
        ch -= 1
      print()

  def pattern19(row):
    for i in range(row):
      for j in range(row - i):
          print("*", end="")
      for j in range(2 * i):
          print(" ", end="")
      for j in range(row - i):
          print("*", end="")
      print()
    for i in range(row):
      for j in range(i + 1):
          print("*", end="")
      for j in range(2 * (row - i - 1)):
          print(" ", end="")
      for j in range(i + 1):
          print("*", end="")
      print()

  def pattern20(row):
      for i in range(row):
        for j in range(i + 1):
            print("*", end="")
        for j in range(2 * (row - i - 1)):
            print(" ", end="")
        for j in range(i + 1):
            print("*", end="")
        print()
      for i in range(row):
        for j in range(row - i):
            print("*", end="")
        for j in range(2 * i):
            print(" ", end="")
        for j in range(row - i):
            print("*", end="")
        print()

  def pattern21(row) :
    for i in range(row) :
      for j in range(row) :
        if i==0 or i==row-1 or j==0 or j==row-1 : print("*",end="")
        else : print(" ",end="")
      print()

  def pattern22(row) :
    for i in range(row) :
      num = 5
      for j in range(row) :
        if i<= j :
          print(num,end="")
        else :
          print(num,end="")
          num -= 1
      count = row-i-1
      for j in range(row-1) :
        if count == 0 :
          num += 1
          print(num,end="")
        else :
          print(num,end="")
          count -= 1
      print()
    for i in range(row-1) :
      num = 5
      for j in range(row) :
        if j< row-i-2 :
          print(num,end="")
          num -= 1
        else :
          print(num,end="")
      count = i
      for j in range(row-1) :
        if count == 0 :
          print(num,end="")
          num += 1
        else :
          print(num,end="")
          count -= 1
      print()


# PatternByPython.pattern1(5)
# PatternByPython.pattern2(5)
# PatternByPython.pattern3(5)
# PatternByPython.pattern4(5)
# PatternByPython.pattern5(5)
# PatternByPython.pattern6(5)
# PatternByPython.pattern7(5)
# PatternByPython.pattern8(5)
# PatternByPython.pattern9(5)
# PatternByPython.pattern10(5)
# PatternByPython.pattern11(5)
# PatternByPython.pattern12(5)
# PatternByPython.pattern13(5)
# PatternByPython.pattern14(5)
# PatternByPython.pattern15(5)
# PatternByPython.pattern16(5)
# PatternByPython.pattern17(5)
# PatternByPython.pattern18(5)
# PatternByPython.pattern19(5)
# PatternByPython.pattern20(5)
# PatternByPython.pattern21(5)
PatternByPython.pattern22(5)