import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class PanelFrame extends JFrame implements ActionListener {
//used to type in student info
    JButton saveButton;
    JTextField tf1, tf2, tf3, tf4, tf5;

    PanelFrame(){

        //buttons and text boxes
        this.setSize(500, 500);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout(10,20));

        this.setVisible(true);

        // Create five panels
        JPanel panel1 = new JPanel();
        JPanel panel2 = new JPanel();
        JPanel panel3 = new JPanel();
        JPanel panel4 = new JPanel();
        JPanel panel5 = new JPanel();

        // Setting color for each panel
        panel1.setBackground(Color.red);
        panel2.setBackground(Color.green);
        panel3.setBackground(Color.yellow);
        panel4.setBackground(Color.magenta);
        panel5.setBackground(Color.blue);

        // Set size for each panel
        panel1.setPreferredSize(new Dimension(100, 100));
        panel2.setPreferredSize(new Dimension(100, 100));
        panel3.setPreferredSize(new Dimension(100, 100));
        panel4.setPreferredSize(new Dimension(100, 100));
        panel5.setPreferredSize(new Dimension(100, 100));

        //
        this.add(panel1, BorderLayout.NORTH);
        this.add(panel2, BorderLayout.WEST);
        this.add(panel3, BorderLayout.EAST);
        this.add(panel4, BorderLayout.SOUTH);
        this.add(panel5, BorderLayout.CENTER);

        tf1 = new JTextField("ID");
        tf2 =new JTextField("Vehicle Model");
        tf3 =new JTextField("Vehicle Brand");
        tf4 =new JTextField("Seating Capacity");
        tf5 =new JTextField("Last Maintenece date DD-MM-YYYY");

        tf1.setBounds(20,20, 250, 40);
        tf2.setBounds(20,70, 250, 40);
        tf3.setBounds(20,120, 250, 40);
        tf4.setBounds(20,170, 250, 40);
        tf5.setBounds(20,220, 250, 40);

        saveButton = new JButton("Save");
        saveButton.setBounds(20,270, 150, 50);
        saveButton.addActionListener(this);

        panel5.setLayout(null);

        panel5.add(tf1);
        panel5.add(tf2);
        panel5.add(tf3);
        panel5.add(tf4);
        panel5.add(tf5);

        panel5.add(saveButton);

    }

    @Override
    public void actionPerformed(ActionEvent e) {//when button is clicekd
        if(e.getSource() == saveButton) {
            // Open a file "vehicle.txt" in append mode

            try {
                //adds info put in to vehicle.txt
                File f = new File("vehicle.txt");
                f.createNewFile();
                FileWriter fw = new FileWriter(f,true);

                String ID = tf1.getText();
                String model = tf2.getText();
                String brand = tf3.getText();
                String seating = tf4.getText();
                String maintenance = tf5.getText();

                String stu_infor =ID + ";" + model + ';' + brand + ';' + seating + ';' + maintenance;
                System.out.println(stu_infor);
                fw.write("\n");
                fw.write(stu_infor);

                fw.close();
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

}
