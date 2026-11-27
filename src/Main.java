import javax.swing.*;
public class Main {
    //https://github.com/greenbuckle/Lab-9
    //login makes the frame invokes loginprocess
    //loginprocess makes text boxes for login and invokes credchek
    //credchek checks username and pass if they match up with list in login.txt and if its a admin account and then invokes vehicle managment
    //vehiclemanagement frame that asks if you want too searach or add a car if youre the admin
    //vehiucle serach checks the vehicle.txt if the id for the cars match and then displays it
    //panel fram is for adding vehicles in which it asks you the info of the vehicle

    public static void main(String[] args) {
       new login();

    }
}