package arrays;

public class TwoDArrays {
    public static void main(String[] args) {

        int[][] numbers = new int[][] {{6, 8, 3, 5}, {10, 2, 7, 4}};
        for (int row = 0; row < numbers.length; row++) {
            for (int column = 0; column < numbers[row].length; column++) {
                System.out.print(numbers[row][column] + " ");
            }
        }
    }
}
