public class Arraydemo9 {
    public static void main(String[] args) {
        int[][] marks = {
                {85, 92, 78},
                {74, 81, 69},
                {90, 88, 95},
                {66, 73, 80}
        };

        System.out.println("Student\tTotal Marks\tAverage Marks");
        for (int i = 0; i < marks.length; i++) {
            int total = 0;
            for (int j = 0; j < marks[i].length; j++) {
                total += marks[i][j];
            }
            double average = (double) total / marks[i].length;
            System.out.printf("%d\t%d\t\t%.2f\n", i + 1, total, average);
        }
    }
}