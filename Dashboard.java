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



public class Dashboard extends JFrame implements ActionListener {

    JLabel title, subtitle, footer, quickActions;
    JLabel totalBooks, totalStudents, issuedBooks, availableBooks;

    JPanel statsPanel;

    JButton addBook, searchBook, issueBook;
    JButton returnBook, student;
    JButton logout, exit, about;

    public Dashboard() {

        setTitle("Library Management System");
        setIconImage(new ImageIcon("assets/library.png").getImage());
        setSize(980,680);
        setLayout(null);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(250,250,248));

        title = new JLabel("Library Management Dashboard");
        title.setFont(new Font("Segoe UI",Font.BOLD,28));
        title.setForeground(new Color(92,64,51));
        title.setBounds(220,20,500,40);
        add(title);

        subtitle = new JLabel("Welcome Administrator");
        subtitle.setFont(new Font("Segoe UI",Font.PLAIN,16));
        subtitle.setForeground(Color.GRAY);
        subtitle.setBounds(350,60,250,25);
        add(subtitle);

        statsPanel = new JPanel(null);
        statsPanel.setBounds(70,100,840,150);
        statsPanel.setBackground(new Color(255,248,240));
        statsPanel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(216,195,165),2));

        add(statsPanel);

        totalBooks = createStatLabel(40,30);
        totalStudents = createStatLabel(450,30);
        issuedBooks = createStatLabel(40,90);
        availableBooks = createStatLabel(450,90);

        refreshStats();

        quickActions = new JLabel("Quick Actions");
        quickActions.setFont(new Font("Segoe UI",Font.BOLD,20));
        quickActions.setForeground(new Color(92,64,51));
        quickActions.setBounds(70,280,200,30);
        add(quickActions);

        addBook = createButton("Add Book",70,330);
        searchBook = createButton("Search Book",290,330);
        issueBook = createButton("Issue Book",510,330);
        returnBook = createButton("Return Book",730,330);

        student = createButton("Student",180,430);
        logout = createButton("Logout",400,430);
        exit = createButton("Exit",620,430);

        about = createButton("About",400,510);

        footer = new JLabel(
                "Library Management System | Developed by Pragya Pathak");

        footer.setFont(new Font("Segoe UI",Font.ITALIC,13));
        footer.setForeground(Color.GRAY);
        footer.setBounds(270,610,420,20);
        add(footer);

        setVisible(true);
    }

    private JLabel createStatLabel(int x,int y){

        JLabel label = new JLabel();

        label.setBounds(x,y,300,25);

        label.setFont(new Font("Segoe UI",Font.BOLD,16));

        label.setForeground(new Color(92,64,51));

        statsPanel.add(label);

        return label;
    }

    private JButton createButton(String text,int x,int y){

        JButton button = new JButton(text);

        button.setBounds(x,y,180,50);

        button.setFont(new Font("Segoe UI",Font.BOLD,15));

        button.setBackground(new Color(232,180,160));

        button.setForeground(new Color(92,64,51));

        button.setFocusPainted(false);

        button.setBorder(
                BorderFactory.createLineBorder(
                        new Color(216,195,165)));

        button.addActionListener(this);

        add(button);

        return button;
    }

    private void refreshStats(){

        totalBooks.setText(
                "Total Books : "
                + DashboardDatabase.getTotalBooks());

        totalStudents.setText(
                "Total Students : "
                + DashboardDatabase.getTotalStudents());

        issuedBooks.setText(
                "Books Issued : "
                + DashboardDatabase.getIssuedBooks());

        availableBooks.setText(
                "Available Books : "
                + DashboardDatabase.getAvailableBooks());

    }

        public void actionPerformed(ActionEvent e) {

        if(e.getSource() == addBook){

            new AddBookFrame();
            refreshStats();

        }

        else if(e.getSource() == searchBook){

            new SearchBookFrame();

        }

        else if(e.getSource() == issueBook){

            new IssueBookFrame();
            refreshStats();

        }

        else if(e.getSource() == returnBook){

            new ReturnBookFrame();
            refreshStats();

        }

        else if(e.getSource() == student){

            new StudentFrame();
            refreshStats();

        }

        else if(e.getSource() == logout){

            dispose();
            new LoginFrame();

        }

        else if(e.getSource() == exit){

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to exit?",
                    "Exit",
                    JOptionPane.YES_NO_OPTION);

            if(choice == JOptionPane.YES_OPTION){

                System.exit(0);

            }

        }

        else if(e.getSource() == about){

            JOptionPane.showMessageDialog(
                    this,
                    "Library Management System"
                    + "\n\nVersion : 1.0"
                    + "\nDeveloped by Pragya Pathak"
                    + "\nLanguage : Java Swing"
                    + "\nDatabase : MySQL");

        }

    }

}