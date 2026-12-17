public class Main {

    public static InputArgs parseCmdArgs(String[] args) {
        if (args.length != 2) {
            throw new IllegalArgumentException(
                    "Specify input and output files");
        }

        InputArgs result = new InputArgs();

        result.inputFile = args[0];
        result.outputFile = args[1];

        return result;
    }

    public static void main(String[] args) {
        try {
            InputArgs params = parseCmdArgs(args);

            int[][] a = MatrixUtils.readFromFile(
                    params.inputFile);

            int[][] result = MatrixUtils.solve(a);

            MatrixUtils.writeToFile(
                    result, params.outputFile);

            System.out.println("Done");

        } catch (Exception e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}