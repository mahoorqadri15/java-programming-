import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class CurrencyConverter extends JFrame implements ActionListener {
    private JTextField amountField;
    private JComboBox<String> fromCurrency, toCurrency;
    private JButton convertButton;
    private JLabel resultLabel;

    // Simple exchange rates (static for demo)
    private HashMap<String, Double> rates;

    public CurrencyConverter() {
        // Frame setup
        setTitle("Currency Converter");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Initialize exchange rates (base: 1 USD)
        rates = new HashMap<>();
        rates.put("USD", 1.0);
        rates.put("EUR", 0.92);   // 1 USD ≈ 0.92 EUR
        rates.put("INR", 83.0);   // 1 USD ≈ 83 INR
        rates.put("GBP", 0.78);   // 1 USD ≈ 0.78 GBP

        // Components
        JLabel amountLabel = new JLabel("Enter Amount:");
        amountField = new JTextField();

        JLabel fromLabel = new JLabel("From Currency:");
        fromCurrency = new JComboBox<>(rates.keySet().toArray(new String[0]));

        JLabel toLabel = new JLabel("To Currency:");
        toCurrency = new JComboBox<>(rates.keySet().toArray(new String[0]));

        convertButton = new JButton("Convert");
        convertButton.addActionListener(this);

        resultLabel = new JLabel("Result: ");

        // Layout
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.add(amountLabel); panel.add(amountField);
        panel.add(fromLabel);   panel.add(fromCurrency);
        panel.add(toLabel);     panel.add(toCurrency);
        panel.add(convertButton); panel.add(resultLabel);

        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double amount = Double.parseDouble(amountField.getText());
            String from = (String) fromCurrency.getSelectedItem();
            String to = (String) toCurrency.getSelectedItem();

            // Conversion logic
            double usdAmount = amount / rates.get(from); // convert to USD
            double converted = usdAmount * rates.get(to); // then to target currency
            converted = Math.round(converted * 100.0) / 100.0; // round to 2 decimals

            resultLabel.setText("Result: " + converted + " " + to);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CurrencyConverter().setVisible(true);
        });
    }
}
