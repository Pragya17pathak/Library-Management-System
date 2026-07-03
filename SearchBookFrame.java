import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class SearchBookFrame extends JFrame implements ActionListener {

    JLabel title, subtitle, searchLabel;
    JTextField searchField;
    JButton searchButton, clearButton, backButton;

    public SearchBookFrame() {

        setTitle("Library Management System");
        setIconImage(new ImageIcon("assets/library.png").getImage());
        setSize(700,420);
        setLayout(null);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(new Color(250,250,248));

        title = new JLabel("Library Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD,26));
        title.setForeground(new Color(92,64,51));
        title.setBounds(160,20,380,35);
        add(title);

        subtitle = new JLabel("Search Book");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN,18));
        subtitle.setForeground(Color.GRAY);
        subtitle.setBounds(285,55,150,25);
        add(subtitle);

        searchLabel = new JLabel("Book Name / Book ID");
        searchLabel.setFont(new Font("Segoe UI",Font.BOLD,15));
        searchLabel.setForeground(new Color(92,64,51));
        searchLabel.setBounds(70,140,160,30);
        add(searchLabel);

        searchField = new JTextField();
        searchField.setFont(new Font("Segoe UI",Font.PLAIN,15));
        searchField.setBounds(240,140,320,35);
        add(searchField);

        searchButton = createButton("Search",70,280);
        clearButton = createButton("Clear",270,280);
        backButton = createButton("Back",470,280);

        setVisible(true);
    }

    private JButton createButton(String text,int x,int y){

        JButton button = new JButton(text);

        button.setBounds(x,y,140,40);
        button.setFont(new Font("Segoe UI",Font.BOLD,15));
        button.setBackground(new Color(232,180,160));
        button.setForeground(new Color(92,64,51));
        button.setBorder(BorderFactory.createLineBorder(new Color(216,195,165)));
        button.setFocusPainted(false);

        button.addActionListener(this);
        add(button);

        return button;
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==searchButton){

            if(searchField.getText().isEmpty()){

                JOptionPane.showMessageDialog(this,
                        "Please enter Book Name or Book ID");
                return;

            }

            try{

                ResultSet rs = BookDatabase.searchBook(searchField.getText());

                if(rs.next()){

                    String details =
                            "Book ID : " + rs.getInt("book_id") +
                            "\nTitle : " + rs.getString("title") +
                            "\nAuthor : " + rs.getString("author") +
                            "\nCategory : " + rs.getString("category") +
                            "\nQuantity : " + rs.getInt("quantity") +
                            "\nAvailable : " + rs.getInt("available");

                    JOptionPane.showMessageDialog(this, details);

                }
                else{

                    JOptionPane.showMessageDialog(this,
                            "Book Not Found!");

                }

            }
            catch(Exception ex){

                JOptionPane.showMessageDialog(this,
                        "Error while searching!");

            }

        }

        else if(e.getSource()==clearButton){

            searchField.setText("");

        }

        else if(e.getSource()==backButton){

            dispose();

        }

    }

}