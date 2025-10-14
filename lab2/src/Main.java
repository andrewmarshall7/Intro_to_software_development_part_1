public class Main {
    public static void main(String[] args) {
        int[] numbers = {1, 3, -5, 0, 4, 6, 8};
        int sumOfNumbers = 0;
        for (int i = 0; i < numbers.length; i++) {
            sumOfNumbers += numbers[i];
        }
        System.out.println("sum of numbers: " + sumOfNumbers);
        int miniumNumber = Integer.MAX_VALUE;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < miniumNumber) {
                miniumNumber = numbers[i];
            }
        }
        System.out.println("minimum number: " + miniumNumber);
        double doubleSumOfNumbers = (double) sumOfNumbers;
        double averageOfNumbers = doubleSumOfNumbers / numbers.length;
        System.out.println("average of numbers: " + averageOfNumbers);
        int maximumNumber = Integer.MIN_VALUE;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > maximumNumber) {
                maximumNumber = numbers[i];
            }
        }
        System.out.println("maximum number" + maximumNumber);
        int indexOfZero = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == 0) {
                indexOfZero = i;
            }
        }
        System.out.println("index of zero: " + indexOfZero);
        Grades grades = new Grades();
        String[] studentNames = {"Andrew", "Sharj", "Harris", "Magda", "George"};
        int[] studentMarks = {2, 64, 71, 59, 79};
        for (int i = 0; i < studentMarks.length; i++) {
            studentNames[i] += ": " + grades.getGrade(studentMarks[i]);
            System.out.println(studentNames[i]);
        }
        Account account = new Account();
        double currentMoney = 101;
        double interstRate = 5;
        int yearsToDouble = account.account(currentMoney, interstRate);
        System.out.println(yearsToDouble);
        Table table = new Table();
        int[][] tableMulti = table.multiplicationTable();
        for (int i = 0; i<10; i++) {
            for (int j=0; j<10; j++) {
                System.out.printf("%5d", tableMulti[i][j]);
            }
            System.out.println(" ");
        }
        Cards cards = new Cards();
        String playerWins = cards.winner();
        System.out.println(playerWins + " wins!");


    }
}

