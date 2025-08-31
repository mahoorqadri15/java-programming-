import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GradeCalculator extends JFrame implements ActionListener {
    private JTextField[] subjectFields = new JTextField[5];
    private JButton calculateButton, resetButton;
    private JLabel resultLabel;

    public GradeCalculator() {
        setTitle("Grade Calculator");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));

        // Subject inputs
        for (int i = 0; i < 5; i++) {
            panel.add(new JLabel("Marks for Subject " + (i + 1) + ":"));
            subjectFields[i] = new JTextField();
            panel.add(subjectFields[i]);
        }

        calculateButton = new JButton("Calculate Grade");
        resetButton = new JButton("Reset");

        calculateButton.addActionListener(this);
        resetButton.addActionListener(this);

        resultLabel = new JLabel("Grade: ");

        panel.add(calculateButton); panel.add(resetButton);
        panel.add(resultLabel);

        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == calculateButton) {
            try {
                double total = 0;
                for (int i = 0; i < 5; i++) {
                    double marks = Double.parseDouble(subjectFields[i].getText());
                    if (marks < 0 || marks > 100) {
                        JOptionPane.showMessageDialog(this,
                                "Marks must be between 0 and 100!",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    total += marks;
                }

                double average = total / 5;
                String grade;

                if (average >= 90) grade = "A";
                else if (average >= 75) grade = "B";
                else if (average >= 60) grade = "C";
                else if (average >= 40) grade = "D";
                else grade = "F";

                resultLabel.setText("Grade: " + grade + " (Avg: " + average + ")");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter valid numeric marks!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == resetButton) {
            for (int i = 0; i < 5; i++) subjectFields[i].setText("");
            resultLabel.setText("Grade: ");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GradeCalculator().setVisible(true));
    }
}
