import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.Year;

public class AgeCalculator extends JFrame implements ActionListener {
    private JTextField birthYearField;
    private JButton calculateButton, resetButton;
    private JLabel resultLabel;

    public AgeCalculator() {
        // Frame setup
        setTitle("Age Calculator");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Components
        JLabel birthLabel = new JLabel("Enter Birth Year:");
        birthYearField = new JTextField();

        calculateButton = new JButton("Calculate Age");
        calculateButton.addActionListener(this);

        resetButton = new JButton("Reset");
        resetButton.addActionListener(this);

        resultLabel = new JLabel("Your Age: ");

        // Layout
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.add(birthLabel); panel.add(birthYearField);
        panel.add(calculateButton); panel.add(resetButton);
        panel.add(resultLabel);

        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == calculateButton) {
            try {
                int birthYear = Integer.parseInt(birthYearField.getText());
                int currentYear = Year.now().getValue();

                if (birthYear > currentYear || birthYear < 1900) {
                    JOptionPane.showMessageDialog(this,
                            "Please enter a valid birth year!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int age = currentYear - birthYear;
                resultLabel.setText("Your Age: " + age + " years");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a numeric year!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == resetButton) {
            birthYearField.setText("");
            resultLabel.setText("Your Age: ");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AgeCalculator().setVisible(true);
        });
    }
}
