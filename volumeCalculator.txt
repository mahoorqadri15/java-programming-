import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VolumeCalculator extends JFrame implements ActionListener {
    private JTextField lengthField, widthField, heightField;
    private JButton calculateButton, resetButton;
    private JLabel resultLabel;

    public VolumeCalculator() {
        // Frame setup
        setTitle("Volume Calculator");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Components
        JLabel lengthLabel = new JLabel("Length:");
        lengthField = new JTextField();

        JLabel widthLabel = new JLabel("Width:");
        widthField = new JTextField();

        JLabel heightLabel = new JLabel("Height:");
        heightField = new JTextField();

        calculateButton = new JButton("Calculate Volume");
        calculateButton.addActionListener(this);

        resetButton = new JButton("Reset");
        resetButton.addActionListener(this);

        resultLabel = new JLabel("Volume: ");

        // Layout
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.add(lengthLabel); panel.add(lengthField);
        panel.add(widthLabel);  panel.add(widthField);
        panel.add(heightLabel); panel.add(heightField);
        panel.add(calculateButton); panel.add(resetButton);
        panel.add(resultLabel);

        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == calculateButton) {
            try {
                double length = Double.parseDouble(lengthField.getText());
                double width = Double.parseDouble(widthField.getText());
                double height = Double.parseDouble(heightField.getText());

                double volume = length * width * height;
                resultLabel.setText("Volume: " + volume);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter valid numbers!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == resetButton) {
            // Clear all fields
            lengthField.setText("");
            widthField.setText("");
            heightField.setText("");
            resultLabel.setText("Volume: ");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new VolumeCalculator().setVisible(true);
        });
    }
}
