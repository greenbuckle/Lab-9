import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VehicleManagement extends JFrame implements ActionListener {

    private JButton addButton;
    private JButton searchButton;

    //the admin system screen
    public VehicleManagement() {
        setTitle("Transport Management System");
        setSize(400, 200);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        addButton = new JButton("Add New Vehicle");
        searchButton = new JButton("Search Vehicle");

        add(addButton);
        add(searchButton);

        // Register event listeners
        addButton.addActionListener(this);
        searchButton.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) { //when add button is clicked it adds info boxes so that it can type in
            System.out.println("Add New Vehicle clicked");
            PanelFrame PF=new PanelFrame();
        }
        else if (e.getSource() == searchButton) { //search button brings up search system
            System.out.println("Search Vehicle clicked");
            VehicleSearch SS=new VehicleSearch();
        }
    }

    public static void main(String[] args) {
        new VehicleManagement();
    }
}
