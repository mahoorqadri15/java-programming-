import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizApp extends JFrame implements ActionListener {
    private JRadioButton option1, option2, option3, option4;
    private JButton submitButton;
    private ButtonGroup group;

    public QuizApp() {
        setTitle("Simple Quiz Application");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel questionLabel = new JLabel("Q: What is the capital of France?");
        
        option1 = new JRadioButton("Berlin");
        option2 = new JRadioButton("Madrid");
        option3 = new JRadioButton("Paris"); // correct
        option4 = new JRadioButton("Rome");

        group = new ButtonGroup();
        group.add(option1);
        group.add(option2);
        group.add(option3);
        group.add(option4);

        submitButton = new JButton("Submit");
        submitButton.addActionListener(this);

        JPanel panel = new JPanel(new GridLayout(6, 1));
        panel.add(questionLabel);
        panel.add(option1);
        panel.add(option2);
        panel.add(option3);
        panel.add(option4);
        panel.add(submitButton);

        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (option3.isSelected()) {
            JOptionPane.showMessageDialog(this, "Correct! 🎉");
        } else if (option1.isSelected() || option2.isSelected() || option4.isSelected()) {
            JOptionPane.showMessageDialog(this, "Wrong Answer ❌");
        } else {
            JOptionPane.showMessageDialog(this, "Please select an option!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new QuizApp().setVisible(true));
    }
}
