import java.awt.Color;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JProgressBar;

public class SplashScreen extends JFrame {

    JProgressBar bar;
    JLabel loading;

    public SplashScreen() {

        setTitle("Library Management System");
        setIconImage(new ImageIcon("assets/library.png").getImage());
        setSize(600,350);
        setLayout(null);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(250,250,248));

        JLabel title = new JLabel("Library Management System");
        title.setBounds(90,50,450,40);
        title.setFont(new Font("Segoe UI",Font.BOLD,30));
        title.setForeground(new Color(92,64,51));
        add(title);

        JLabel developer = new JLabel("Developed by Pragya Pathak");
        developer.setBounds(185,100,250,25);
        developer.setFont(new Font("Segoe UI",Font.PLAIN,16));
        developer.setForeground(Color.GRAY);
        add(developer);

        loading = new JLabel("Loading...");
        loading.setBounds(250,180,100,20);
        loading.setFont(new Font("Segoe UI",Font.BOLD,14));
        add(loading);

        bar = new JProgressBar();
        bar.setBounds(90,210,420,25);
        bar.setStringPainted(true);
        add(bar);

        setVisible(true);

        for(int i=0;i<=100;i++){

            try{

                Thread.sleep(30);

            }
            catch(Exception e){}

            bar.setValue(i);

        }

        dispose();

        new LoginFrame();

    }

}