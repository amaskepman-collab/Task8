
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Window extends JFrame {

    private JTable table = new JTable(3, 3);

    private JButton loadButton = new JButton("Load");
    private JButton saveButton = new JButton("Save");
    private JButton solveButton = new JButton("Solve");
    private JButton sizeButton = new JButton("Size");

    public Window() {
        setTitle("Task 8 - Variant 22");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        panel.add(loadButton);
        panel.add(saveButton);
        panel.add(solveButton);
        panel.add(sizeButton);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadButton.addActionListener(e -> loadFile());
        saveButton.addActionListener(e -> saveFile());
        solveButton.addActionListener(e -> solve());
        sizeButton.addActionListener(e -> changeSize());

        showMatrix(new int[3][3]);
    }

    private void showMatrix(int[][] a) {
        int rows = a.length;
        int cols = rows == 0 ? 0 : a[0].length;

        table.setModel(new DefaultTableModel(rows, cols));

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                table.setValueAt(a[i][j], i, j);
            }
        }
    }

    private int[][] readMatrix() {
        if (table.isEditing()) {
            table.getCellEditor().stopCellEditing();
        }

        int rows = table.getRowCount();
        int cols = table.getColumnCount();

        int[][] a = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                a[i][j] = Integer.parseInt(
                        table.getValueAt(i, j).toString());
            }
        }

        return a;
    }

    private void loadFile() {
        JFileChooser chooser = new JFileChooser();

        if (chooser.showOpenDialog(this)
                == JFileChooser.APPROVE_OPTION) {

            try {
                int[][] a = MatrixUtils.readFromFile(
                        chooser.getSelectedFile().getPath());

                showMatrix(a);

            } catch (Exception e) {
                showError(e);
            }
        }
    }

    private void saveFile() {
        JFileChooser chooser = new JFileChooser();

        if (chooser.showSaveDialog(this)
                == JFileChooser.APPROVE_OPTION) {

            try {
                int[][] a = readMatrix();

                MatrixUtils.writeToFile(a,
                        chooser.getSelectedFile().getPath());

            } catch (Exception e) {
                showError(e);
            }
        }
    }

    private void solve() {
        try {
            int[][] a = readMatrix();
            int[][] result = MatrixUtils.solve(a);

            showMatrix(result);

        } catch (Exception e) {
            showError(e);
        }
    }

    private void changeSize() {
        try {
            String r = JOptionPane.showInputDialog(
                    this, "Rows:");

            String c = JOptionPane.showInputDialog(
                    this, "Columns:");

            if (r == null || c == null) {
                return;
            }

            int rows = Integer.parseInt(r);
            int cols = Integer.parseInt(c);

            if (rows <= 0 || cols <= 0) {
                throw new IllegalArgumentException(
                        "Invalid size");
            }

            showMatrix(new int[rows][cols]);

        } catch (Exception e) {
            showError(e);
        }
    }

    private void showError(Exception e) {
        JOptionPane.showMessageDialog(this,
                e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new Window().setVisible(true));
    }
}
