//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    int[][] twoDArray = new int[3][3];
    Scanner newScanner = new Scanner(System.in);


    for (int i =0;i<twoDArray.length;i++){
        for(int j =0;j<twoDArray[i].length;j++){
            if (newScanner.hasNextInt()) {
                twoDArray[i][j] = newScanner.nextInt();
            } else {
                String badInput = newScanner.next();
                throw new InputMismatchException("Expected an integer, but got: " + badInput);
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
//https://github.com/saigha1/2DArray.git