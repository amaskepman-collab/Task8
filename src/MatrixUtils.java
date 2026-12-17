
import java.io.*;
import java.util.*;

public class MatrixUtils {

    public static boolean isZeroRow(int[][] a, int row) {
        for (int j = 0; j < a[row].length; j++) {
            if (a[row][j] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZeroColumn(int[][] a, int col) {
        for (int i = 0; i < a.length; i++) {
            if (a[i][col] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isRectangular(int[][] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i].length != a[0].length) {
                return false;
            }
        }
        return true;
    }

    public static int[][] solve(int[][] a) {
        if (!isRectangular(a)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        if (a.length == 0) {
            return new int[0][0];
        }

        int rows = 0;
        int cols = 0;

        for (int i = 0; i < a.length; i++) {
            if (!isZeroRow(a, i)) {
                rows++;
            }
        }

        for (int j = 0; j < a[0].length; j++) {
            if (!isZeroColumn(a, j)) {
                cols++;
            }
        }

        int[][] result = new int[rows][cols];

        int r = 0;

        for (int i = 0; i < a.length; i++) {
            if (!isZeroRow(a, i)) {
                int c = 0;

                for (int j = 0; j < a[i].length; j++) {
                    if (!isZeroColumn(a, j)) {
                        result[r][c] = a[i][j];
                        c++;
                    }
                }

                r++;
            }
        }

        return result;
    }

    public static int[][] readFromFile(String fileName)
            throws IOException {

        ArrayList<int[]> rows = new ArrayList<>();

        try (Scanner scanner = new Scanner(new File(fileName))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();

                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\\s+");
                int[] row = new int[parts.length];

                for (int j = 0; j < parts.length; j++) {
                    row[j] = Integer.parseInt(parts[j]);
                }

                rows.add(row);
            }
        }

        int[][] a = rows.toArray(new int[0][]);

        if (!isRectangular(a)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        return a;
    }

    public static void writeToFile(int[][] a, String fileName)
            throws IOException {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(fileName))) {

            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < a[i].length; j++) {
                    if (j > 0) {
                        writer.write(" ");
                    }

                    writer.write(String.valueOf(a[i][j]));
                }

                writer.newLine();
            }
        }
    }
}
