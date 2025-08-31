import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TipCalculator extends JFrame implements ActionListener {
    private JTextField billField;
    private JComboBox<String> tipPercentBox;
    private JButton calculateButton;
    private JLabel resultLabel;

    public TipCalculator() {
        setTitle("Tip Calculator");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel billLabel = new JLabel("Enter Bill Amount:");
        billField = new JTextField();

        JLabel tipLabel = new JLabel("Select Tip %:");
        String[] tips = {"10", "15", "20"};
        tipPercentBox = new JComboBox<>(tips);

        calculateButton = new JButton("Calculate Tip");
        calculateButton.addActionListener(this);

        resultLabel = new JLabel("Tip Amount: ");

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.add(billLabel); panel.add(billField);
        panel.add(tipLabel); panel.add(tipPercentBox);
        panel.add(calculateButton); panel.add(resultLabel);

        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double bill = Double.parseDouble(billField.getText());
            double percent = Double.parseDouble((String) tipPercentBox.getSelectedItem());
            double tip = bill * percent / 100;
            resultLabel.setText("Tip Amount: " + String.format("%.2f", tip));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid bill amount!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TipCalculator().setVisible(true));
    }
}
