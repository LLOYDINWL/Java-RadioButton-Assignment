import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PetRadioButtons extends JFrame implements ActionListener {

    JRadioButton bird, cat, dog, rabbit, pig;
    ButtonGroup group;

    public PetRadioButtons() {
        // Set up the window
        setTitle("Radio Button Demo");
        setSize(400, 300);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create radio buttons
        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        // Group them so only one can be selected
        group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        // Add action listeners
        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        // Add to window
        add(bird);
        add(cat);
        add(dog);
        add(rabbit);
        add(pig);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String selectedPet = e.getActionCommand();
        JOptionPane.showMessageDialog(
            this,
            "You selected: " + selectedPet
        );
    }

    public static void main(String[] args) {
        // Use SwingUtilities for thread safety
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new PetRadioButtons();
            }
        });
    }
}