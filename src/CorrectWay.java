
void main() {
    int[][] twoDArray = new int[3][3];
    Scanner newScanner = new Scanner(System.in);

    for (int i = 0; i < twoDArray.length; i++) {
        for (int j = 0; j < twoDArray[i].length; j++) {
            System.out.print("Enter an integer for [" + i + "][" + j + "]: ");

            // Keep looping until the user enters a valid integer
            while (!newScanner.hasNextInt()) {
                System.out.print("Invalid input. Please enter a whole number: ");
                newScanner.next(); // Discard the bad input (like "4.5" or "abc")
            }

            twoDArray[i][j] = newScanner.nextInt();
        }
    }

    System.out.println("3x3 Matrix:");
    for (int[] row : twoDArray) {
        for (int element : row) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
}
