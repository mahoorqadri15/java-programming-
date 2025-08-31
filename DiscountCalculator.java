import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DiscountCalculator extends JFrame implements ActionListener {
    private JTextField priceField, discountField;
    private JButton calculateButton, resetButton;
    private JLabel resultLabel;

    public DiscountCalculator() {
        setTitle("Discount Calculator");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel priceLabel = new JLabel("Original Price:");
        priceField = new JTextField();

        JLabel discountLabel = new JLabel("Discount %:");
        discountField = new JTextField();

        calculateButton = new JButton("Calculate");
        calculateButton.addActionListener(this);

        resetButton = new JButton("Reset");
        resetButton.addActionListener(this);

        resultLabel = new JLabel("Final Price: ");

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.add(priceLabel); panel.add(priceField);
        panel.add(discountLabel); panel.add(discountField);
        panel.add(calculateButton); panel.add(resetButton);
        panel.add(resultLabel);

        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == calculateButton) {
            try {
                double price = Double.parseDouble(priceField.getText());
                double discount = Double.parseDouble(discountField.getText());

                double finalPrice = price - (price * discount / 100);
                resultLabel.setText("Final Price: " + finalPrice);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid numbers!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == resetButton) {
            priceField.setText("");
            discountField.setText("");
            resultLabel.setText("Final Price: ");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DiscountCalculator().setVisible(true));
    }
}
