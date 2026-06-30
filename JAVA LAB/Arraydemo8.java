public class Arraydemo8 {
    public static void main(String[] args) {
        int[][] original = {
                {1, 2, 3},
                {4, 5, 6}
        };

        System.out.println("Original matrix:");
        for (int i = 0; i < original.length; i++) {
            for (int j = 0; j < original[0].length; j++) {
                System.out.print(original[i][j] + " ");
            }
            System.out.println();
        }

        int rows = original.length;
        int cols = original[0].length;


        int[][] transposed = new int[cols][rows];


        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transposed[j][i] = original[i][j];
            }
        }

        System.out.println("Transposed matrix:");
        for (int i = 0; i < transposed.length; i++) {
            for (int j = 0; j < transposed[0].length; j++) {
                System.out.print(transposed[i][j] + " ");
            }
            System.out.println();
        }
    }
}