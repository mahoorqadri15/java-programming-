import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class UnitConverter extends JFrame implements ActionListener {
    private JTextField valueField;
    private JComboBox<String> fromUnit, toUnit;
    private JButton convertButton;
    private JLabel resultLabel;

    public UnitConverter() {
        setTitle("Unit Converter");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel valueLabel = new JLabel("Enter Value:");
        valueField = new JTextField();

        String[] units = {"Meters", "Kilometers", "Grams", "Kilograms"};
        fromUnit = new JComboBox<>(units);
        toUnit = new JComboBox<>(units);

        convertButton = new JButton("Convert");
        convertButton.addActionListener(this);

        resultLabel = new JLabel("Result: ");

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.add(valueLabel); panel.add(valueField);
        panel.add(new JLabel("From:")); panel.add(fromUnit);
        panel.add(new JLabel("To:")); panel.add(toUnit);
        panel.add(convertButton); panel.add(resultLabel);

        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double value = Double.parseDouble(valueField.getText());
            String from = (String) fromUnit.getSelectedItem();
            String to = (String) toUnit.getSelectedItem();
            double result = 0;

            // Conversions
            if (from.equals("Meters") && to.equals("Kilometers")) result = value / 1000;
            else if (from.equals("Kilometers") && to.equals("Meters")) result = value * 1000;
            else if (from.equals("Grams") && to.equals("Kilograms")) result = value / 1000;
            else if (from.equals("Kilograms") && to.equals("Grams")) result = value * 1000;
            else result = value; // same unit

            resultLabel.setText("Result: " + result + " " + to);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UnitConverter().setVisible(true));
    }
}
