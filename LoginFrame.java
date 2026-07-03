import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginFrame extends JFrame implements ActionListener {

    JLabel title;
    JLabel subtitle;
    JLabel userLabel;
    JLabel passLabel;
    JLabel footer;

    JTextField userField;
    JPasswordField passField;

    JButton loginButton;
    JButton clearButton;

    JPanel panel;

    public LoginFrame() {

        setTitle("Library Management System");
        setIconImage(new ImageIcon("assets/library.png").getImage());
        setSize(700,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Background
        getContentPane().setBackground(new Color(250,250,248));

        // Main Panel
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(40,30,600,390);
        panel.setBackground(new Color(255,248,240));
        panel.setBorder(BorderFactory.createLineBorder(new Color(216,195,165),2));
        add(panel);

        // Title
        title = new JLabel("Library Management System");
        title.setBounds(90,25,450,40);
        title.setFont(new Font("Segoe UI",Font.BOLD,30));
        title.setForeground(new Color(92,64,51));
        panel.add(title);

        // Subtitle
        subtitle = new JLabel("Welcome Back Administrator");
        subtitle.setBounds(180,70,250,25);
        subtitle.setFont(new Font("Segoe UI",Font.PLAIN,16));
        subtitle.setForeground(new Color(120,120,120));
        panel.add(subtitle);

        // Username
        userLabel = new JLabel("Username");
        userLabel.setBounds(70,140,120,30);
        userLabel.setFont(new Font("Segoe UI",Font.BOLD,15));
        userLabel.setForeground(new Color(92,64,51));
        panel.add(userLabel);

        userField = new JTextField();
        userField.setBounds(180,140,320,35);
        userField.setFont(new Font("Segoe UI",Font.PLAIN,15));
        userField.setBorder(BorderFactory.createLineBorder(new Color(216,195,165)));
        panel.add(userField);

        // Password
        passLabel = new JLabel("Password");
        passLabel.setBounds(70,200,120,30);
        passLabel.setFont(new Font("Segoe UI",Font.BOLD,15));
        passLabel.setForeground(new Color(92,64,51));
        panel.add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(180,200,320,35);
        passField.setFont(new Font("Segoe UI",Font.PLAIN,15));
        passField.setBorder(BorderFactory.createLineBorder(new Color(216,195,165)));
        panel.add(passField);

        // Login Button
        loginButton = new JButton("Login");
        loginButton.setBounds(150,290,120,45);
        loginButton.setBackground(new Color(232,180,160));
        loginButton.setForeground(new Color(92,64,51));
        loginButton.setFont(new Font("Segoe UI",Font.BOLD,15));
        loginButton.setFocusPainted(false);
        loginButton.setBorder(BorderFactory.createLineBorder(new Color(216,195,165)));
        loginButton.addActionListener(this);
        panel.add(loginButton);

        // Clear Button
        clearButton = new JButton("Clear");
        clearButton.setBounds(330,290,120,45);
        clearButton.setBackground(new Color(232,180,160));
        clearButton.setForeground(new Color(92,64,51));
        clearButton.setFont(new Font("Segoe UI",Font.BOLD,15));
        clearButton.setFocusPainted(false);
        clearButton.setBorder(BorderFactory.createLineBorder(new Color(216,195,165)));

        clearButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                userField.setText("");
                passField.setText("");
                userField.requestFocus();

            }

        });

        panel.add(clearButton);

        // Footer
        footer = new JLabel("Library Management System | Developed by Pragya Pathak");
        footer.setBounds(120,355,360,20);
        footer.setFont(new Font("Segoe UI",Font.ITALIC,13));
        footer.setForeground(new Color(120,120,120));
        panel.add(footer);

        userField.requestFocus();

        getRootPane().setDefaultButton(loginButton);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String username = userField.getText().trim();
        String password = String.valueOf(passField.getPassword()).trim();

        if(username.isEmpty() || password.isEmpty()){

            JOptionPane.showMessageDialog(this,
                    "Please enter Username and Password");

        }
        else{

            JOptionPane.showMessageDialog(this,
                    "Welcome " + username);

            dispose();
            new Dashboard();

        }

    }

    public static void main(String args[]) {

        new LoginFrame();

    }

}