public class Table {
    public int[][] multiplicationTable() {
        int [][] table = new int[10][10];
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= 10; j++) {
                int product = i*j;
                table[i-1][j-1] = product;
            }
        }
        return table;
    }
}
