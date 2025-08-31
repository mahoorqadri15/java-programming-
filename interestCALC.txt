import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class InterestCalculator extends JFrame implements ActionListener {
    private JTextField principalField, rateField, timeField;
    private JButton calculateButton, resetButton;
    private JLabel resultLabel;

    public InterestCalculator() {
        // Frame setup
        setTitle("Simple Interest Calculator");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Components
        JLabel principalLabel = new JLabel("Principal Amount:");
        principalField = new JTextField();

        JLabel rateLabel = new JLabel("Rate of Interest (%):");
        rateField = new JTextField();

        JLabel timeLabel = new JLabel("Time (in years):");
        timeField = new JTextField();

        calculateButton = new JButton("Calculate");
        calculateButton.addActionListener(this);

        resetButton = new JButton("Reset");
        resetButton.addActionListener(this);

        resultLabel = new JLabel("Simple Interest: ");

        // Layout
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.add(principalLabel); panel.add(principalField);
        panel.add(rateLabel);      panel.add(rateField);
        panel.add(timeLabel);      panel.add(timeField);
        panel.add(calculateButton); panel.add(resetButton);
        panel.add(resultLabel);

        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == calculateButton) {
            try {
                double p = Double.parseDouble(principalField.getText());
                double r = Double.parseDouble(rateField.getText());
                double t = Double.parseDouble(timeField.getText());

                // Formula: S.I. = (P × R × T)/100
                double si = (p * r * t) / 100.0;
                si = Math.round(si * 100.0) / 100.0; // round to 2 decimals

                resultLabel.setText("Simple Interest: " + si);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == resetButton) {
            // Clear all fields
            principalField.setText("");
            rateField.setText("");
            timeField.setText("");
            resultLabel.setText("Simple Interest: ");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new InterestCalculator().setVisible(true);
        });
    }
}
