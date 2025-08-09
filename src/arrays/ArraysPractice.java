package arrays;
import java.util.Arrays;
public class ArraysPractice {
public static void main(String[] args) {

   /* int[] numbers = {5, 0, 8, 0, 10};
    for (int i = 0; i < numbers.length; i++) {
        System.out.println(numbers[i] + " ");
    }

    int[] values = new int[20];
    for (int count = 0; count < values.length; count++) {
        values[count] = count + 1;
        System.out.print(values[count] + " ");
    }

    int[] digits = new int[50];
    int counter = 0;
    while (counter < digits.length) {
        digits[counter] = counter + 1;
        System.out.print(digits[counter] + " ");
        counter++;
    }
// sorting arrays
    int[] numbers = {8, 10, 9, 6, 0, 4, 1};
    Arrays.sort(numbers);
    System.out.println(Arrays.toString(numbers));

    //Without inbuild method
    int[] numbers = {8, 10, 9, 6, 0, 4, 1};
    for(int count = 0; count < numbers.length; count++){
        for(int index = 0; index < numbers.length - 1; index++){
            if(numbers[index] > numbers[index + 1]){
                int temp = numbers[index];
                numbers[index] = numbers[index + 1];
                numbers[index + 1] = temp;
            }
        }
    }
    for(int result = 0; result < numbers.length; result ++){
        System.out.print(numbers[result] + " ");
    }

    // example 2
    char[] characters = {'a', 'z', 'b', 'c', 'A', 'D', 'Z', 'C', 'B'};
    for(int index = 0; index < characters.length; index++){
        for(int count = 0; count < characters.length -1; count++){
            if(characters[count] > characters[count + 1]){
                char temp = characters[count];
                characters[count] = characters[count + 1];
                characters[count + 1] = temp;
            }
        }
    }
    for(int result = 0; result < characters.length ; result++){
        System.out.print(characters[result] + " ");
    }

    // sum, product and average in arrays

    int[] values = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    int sum = 0;
    int product = 1;
    double average;
    for (int add = 0; add < values.length; add++) {
        sum += values[add];
        product *= values[add];
    }
    average = (double)sum / values.length;
    System.out.printf("The sum fo the numbers is %d%n ", sum);
    System.out.printf("The product fo the numbers is %d%n ", product);
    System.out.println("The average of the numbers is " + average);

    int[] numbers = {1, 10, 3, 4, 5, 1, 4, 1, 4, 10};
    int[] occurrences = new int[11];

    for (int index = 0; index < numbers.length; index++) {
            occurrences[numbers[index]]++;
    }
    for (int count = 0; count < occurrences.length; count++) {
        if (occurrences[count] > 0) {
            System.out.printf("The occurrences for number %d is %d%n ", count, occurrences[count]);

        }
    }

    int[] maximumMinimum = {12, 72, 66, 70, 91, 9};
    int maximum = maximumMinimum[0];
    int minimum = maximumMinimum[0];
    for (int index = 0; index < maximumMinimum.length; index++) {
        if (maximumMinimum[index] > maximum) {
            maximum = maximumMinimum[index];
        }
        if (maximumMinimum[index] < minimum) {
            minimum = maximumMinimum[index];
        }
    }
    System.out.println("The maximum number is " + maximum);
    System.out.println("The minimum number is " + minimum);

    // Odd and Even number separation

    int[] values = {3, 2, 4, 1, 8, 9, 12, 6, 5, 7};
    int[] temp = new int[values.length];
    int oddval = 0;
    int evenval = values.length -1;
    for (int count = 0; count < values.length; count++) {
        if (values[count] % 2 != 0) {
            temp[oddval] = values[count];
            oddval++;
        }
        else  {
            temp[evenval] = values[count];
            evenval--;
        }

    }
    System.out.println(Arrays.toString(temp));

    // bubble sorting
    int[] digits = {3, 2, 4, 1, 8, 9, 12, 6, 5, 7};
    for (int count = 0; count < digits.length; count++) {
        for (int index = 0; index < digits.length - 1; index++){
           if (digits[index] > digits[index + 1]){
               int temp = digits[index];
               digits[index] = digits[index + 1];
               digits[index + 1] = temp;
           }
        }
    }
    for (int result = 0; result < digits.length; result++) {
        System.out.print(digits[result] + " ");
    }*/

        //for (int count = 0; count <= 30; count++) {
            //System.out.print(count + " ");
        //}
    int[]values = {3, 2, 4, 1, 8, 9, 12, 6};
    int sum = 0;
    for(int i = 0; i < values.length; i++){
        sum += values[i];
    }
    System.out.println("The sum is " + sum);

    int[] arrays = {67, 23, 44, 12, 78, 23};
    int total = 0;
    for(int number : arrays){
        total += number;
    }
    System.out.println("The total is " + total);

    int[] digits = {90, 85, 96, 70, 99, 67};
    for(int i = 0; i < digits.length; i++){
        if(digits[i] < 90){
            digits[i] = digits[i] + 5;
        }
        System.out.println(digits[i]);
    }

    }

}
