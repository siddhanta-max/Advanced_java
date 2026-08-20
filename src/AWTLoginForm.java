import java.awt.*;
import java.awt.event.*;

public class AWTLoginForm extends Frame implements ActionListener {

    // AWT Components
    TextField userText, passText;
    Button loginButton;
    Label messageLabel;

    public AWTLoginForm() {
        // Frame Settings
        setTitle("AWT Login Form");
        setSize(300, 200);
        setLayout(new FlowLayout());

        // Initializing Components
        Label userLabel = new Label("Username:");
        userText = new TextField(20);

        Label passLabel = new Label("Password:");
        passText = new TextField(20);
        passText.setEchoChar('*'); // Hide password characters

        loginButton = new Button("Login");
        messageLabel = new Label("Enter credentials to login.");

        // Adding Components to Frame
        add(userLabel);
        add(userText);
        add(passLabel);
        add(passText);
        add(loginButton);
        add(messageLabel);

        // Event Handling
        loginButton.addActionListener(this);

        // Window closing event
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    // Handle Button Clicks
    @Override
    public void actionPerformed(ActionEvent e) {
        String username = userText.getText();
        String password = passText.getText();

        if (username.equals("admin") && password.equals("password123")) {
            messageLabel.setText("Login Successful!");
            messageLabel.setForeground(Color.GREEN);
        } else {
            messageLabel.setText("Invalid Credentials.");
            messageLabel.setForeground(Color.RED);
        }
    }

    public static void main(String[] args) {
        new AWTLoginForm();
    }
}