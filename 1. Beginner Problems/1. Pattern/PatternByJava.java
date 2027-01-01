public class PatternByJava {

  public static void pattern1(int row) {
    for(int i=0; i<row; i++) {
      for(int j=0; j<row; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }

  public static void pattern2(int row) {
    for(int i=0; i<row; i++) {
      for(int j=0; j<=i; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }

  public static void pattern3(int row) {
    for(int i=0; i<row; i++) {
      int count = 1;
      for(int j=0; j<=i; j++) {
        System.out.print(count);
        count += 1;
      }
      System.out.println();
    }
  }

  public static void pattern4(int row) {
    int count = 1;
    for(int i=0; i<row; i++) {
      for(int j=0; j<=i; j++) {
        System.out.print(count);
      }
      count += 1;
      System.out.println();
    }
  }

  public static void pattern5(int row) {
    for(int i=0; i<row; i++) {
      for(int j=0; j<row-i; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }

  public static void pattern6(int row) {
    for(int i=0; i<row; i++) {
      int count = 1;
      for(int j=0; j<row-i; j++) {
        System.out.print(count);
        count += 1;
      }
      System.out.println();
    }
  }

  public static void pattern7(int row) {
    for(int i=0; i<row; i++) {
      for(int j=0; j<row-i-1; j++) {
        System.out.print(" ");
      }
      for(int j=0; j<2*i+1; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }

  public static void pattern8(int row) {
    for(int i=0; i<row; i++) {
      for(int j=0; j<i; j++) {
        System.out.print(" ");
      }
      for(int j=0; j<2*(row-i)-1; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }

  public static void pattern9(int row) {
    pattern7(row);
    pattern8(row);
  }

  public static void pattern10(int row) {
    pattern2(row);
    pattern5(row-1);
  }

  public static void pattern11(int row) {
    for(int i=0; i<row; i++) {
      int num = (i%2==0) ? 1 : 0;
      for(int j=0; j<=i; j++) {
        System.out.print(num+"");
        num = (num == 0) ? 1 : 0;
      }
      System.out.println();
    }
  }

  public static void pattern12(int row) {
    for(int i=0; i<row; i++) {
      int num = 1;
      for(int j=0; j<=i; j++) {
        System.out.print(num);
        num += 1;
      }
      for(int j=0; j<2*(row-i-1); j++) {
        System.out.print(" ");
      }
      num = i+1;
      for(int j=0; j<=i; j++) {
        System.out.print(num);
        num -= 1;
      }
      System.out.println();
    }
  }

  public static void pattern13(int row) {
    int num = 1;
    for(int i=0; i<row; i++) {
      for(int j=0; j<=i; j++) {
        System.out.print(num+" ");
        num += 1;
      }
      System.out.println();
    }
  }

  public static void pattern14(int row) {
    for(int i=0; i<row; i++) {
      char ch = 'A';
      for(int j=0; j<=i; j++) {
        System.out.print(ch+" ");
        ch += 1;
      }
      System.out.println();
    }
  }

  public static void pattern15(int row) {
    for(int i=0; i<row; i++) {
      char ch = 'A';
      for(int j=0; j<row-i; j++) {
        System.out.print(ch+"");
        ch += 1;
      }
      System.out.println();
    }
  }

  public static void pattern16(int row) {
    char ch = 'A';
    for(int i=0; i<row; i++) {
      for(int j=0; j<row-i; j++) {
        System.out.print(ch+"");
      }
      ch += 1;
      System.out.println();
    }
  }

  public static void pattern17(int row) {
    for (int i = 0; i < row; i++) {
      for (int j = 0; j < row - i - 1; j++) {
          System.out.print(" ");
      }
      for (int j = 0; j <= i; j++) {
          System.out.print((char) ('A' + j));
      }
      for (int j = i - 1; j >= 0; j--) {
          System.out.print((char) ('A' + j));
      }
      System.out.println();
    }
  }

  public static void pattern18(int row) {
    for(int i=0; i<row; i++) {
      char ch = (char)('A'+row-i-1);
      for(int j=0; j<=i; j++) {
        System.out.print(ch+" ");
        ch += 1;
      }
      System.out.println();
    }
  }

  public static void pattern19(int row) {
    for(int i=0; i<row; i++) {
      for(int j=0; j<row-i; j++) {
        System.out.print("*");
      }
      for(int j=0; j<2*i; j++) {
        System.out.print(" ");
      }
      for(int j=0; j<row-i; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
    for(int i=0; i<row; i++) {
      for(int j=0; j<=i; j++) {
        System.out.print("*");
      }
      for(int j=0; j<2*(row-i-1); j++) {
        System.out.print(" ");
      }
      for(int j=0; j<=i; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }

  public static void pattern20(int row) {
    for(int i=0; i<row; i++) {
      for(int j=0; j<=i; j++) {
        System.out.print("*");
      }
      for(int j=0; j<2*(row-i-1); j++) {
        System.out.print(" ");
      }
      for(int j=0; j<=i; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
    for(int i=0; i<row; i++) {
      for(int j=0; j<row-i; j++) {
        System.out.print("*");
      }
      for(int j=0; j<2*i; j++) {
        System.out.print(" ");
      }
      for(int j=0; j<row-i; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }

  public static void pattern21(int row) {
    for(int i=0; i<row; i++) {
      for(int j=0; j<row; j++) {
        if(i==0 || i==row-1 || j==0 || j==row-1) System.out.print("*");
        else System.out.print(" ");
      }
      System.out.println();
    }
  }

  public static void pattern22(int row) {
    for(int i=0; i<row; i++) {
      int num = 5;
      for(int j=0; j<row; j++) {
        if(i <= j) {
          System.out.print(num);
        } else {
          System.out.print(num);
          num -= 1;
        }
      } 
      int count = row-i-1;
      for(int j=0; j<row-1; j++) {
        if(count == 0) {
          num += 1;
          System.out.print(num);
        } else {
          System.out.print(num);
          count -= 1;
        }
      } 
      System.out.println();
    }
    for(int i=0; i<row-1; i++) {
      int num = 5;
      for(int j=0; j<row; j++) {
        if(j < row-i-2) {
          System.out.print(num);
          num -= 1;
        } else {
          System.out.print(num);
        }
      } 
      int count = i;
      for(int j=0; j<row-1; j++) {
        if(count == 0) {
          System.out.print(num);
          num += 1;
        } else {
          System.out.print(num);
          count -= 1;
        }
      } 
      System.out.println();
    }
  } 

  public static void main(String[] args) {
    // pattern1(5);
    // pattern2(5);
    // pattern3(5);
    // pattern4(5);
    // pattern5(5);
    // pattern6(5);
    // pattern7(5);
    // pattern8(5);
    // pattern9(5);
    // pattern10(5);
    // pattern11(5);
    // pattern12(5);
    // pattern13(5);
    // pattern14(5);
    // pattern15(5);
    // pattern16(5);
    // pattern17(5);
    // pattern18(5);
    // pattern19(5);
    // pattern20(5);
    // pattern21(5);
    // pattern22(5);
  }
}