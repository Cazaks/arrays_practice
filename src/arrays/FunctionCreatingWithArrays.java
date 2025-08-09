package arrays;

import java.util.Arrays;
public class FunctionCreatingWithArrays {
    public static int[] printArray() {
      int[]digits = new int[30];
      for (int count = 0; count < digits.length; count++) {
        digits[count] = count + 1;
        System.out.print(digits[count] + " ");
      }
      return digits;
    }

public static void main(String[] args) {
        int[] digits = printArray();
        for(int digit : digits) {
            System.out.print(digit + " ");
        }

//    System.out.println(Arrays.toString(digits));
}
}
