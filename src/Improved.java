void main() {
    int[][] twoDArray = new int[3][3];
    Scanner newScanner = new Scanner(System.in);


    for (int i =0;i<twoDArray.length;i++){
        for(int j =0;j<twoDArray[i].length;j++){
            double input = newScanner.nextDouble();

            //This uses modulo to check if the input is an integer
            if (input % 1 == 0) {
                twoDArray[i][j] = (int) input;
            } else {
                throw new IllegalArgumentException("Decimals are not allowed: " + input);
            }
        }
    }

    System.out.println("3x3 Matrix:");
    for (int[] ele : twoDArray){
        for(int element : ele){
            System.out.println(element);
        }
        System.out.println();
    }
}
