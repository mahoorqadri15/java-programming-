import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BMICalculator extends JFrame implements ActionListener {
    // Components
    private JTextField weightField, heightField;
    private JButton calculateButton;
    private JLabel resultLabel, categoryLabel;

    public BMICalculator() {
        // Frame Title
        setTitle("BMI Calculator");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel for input fields and button
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2, 10, 10));

        // Labels and TextFields
        panel.add(new JLabel("Enter Weight (in pounds):"));
        weightField = new JTextField();
        panel.add(weightField);

        panel.add(new JLabel("Enter Height (in inches):"));
        heightField = new JTextField();
        panel.add(heightField);

        calculateButton = new JButton("Calculate BMI");
        calculateButton.addActionListener(this);
        panel.add(calculateButton);

        resultLabel = new JLabel("BMI: ");
        panel.add(resultLabel);

        categoryLabel = new JLabel("Category: ");
        panel.add(categoryLabel);

        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double weight = Double.parseDouble(weightField.getText());
            double height = Double.parseDouble(heightField.getText());

            // BMI Formula
            double bmi = 703 * weight / (height * height);
            bmi = Math.round(bmi * 10.0) / 10.0; // rounding to 1 decimal place

            resultLabel.setText("BMI: " + bmi);

            // Determine category
            String category;
            if (bmi < 18.5) {
                category = "Underweight";
            } else if (bmi < 25.0) {
                category = "Normal";
            } else if (bmi < 30.0) {
                category = "Overweight";
            } else {
                category = "Obese";
            }

            categoryLabel.setText("Category: " + category);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BMICalculator().setVisible(true);
        });
    }
}
