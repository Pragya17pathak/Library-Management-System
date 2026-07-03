import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class ReturnBookFrame extends JFrame implements ActionListener {

    JLabel title, subtitle;
    JLabel issueIdLabel, bookIdLabel, returnDateLabel;

    JTextField issueIdField, bookIdField, returnDateField;

    JButton returnButton, clearButton, backButton;

    public ReturnBookFrame(){

        setTitle("Library Management System");
        setIconImage(new ImageIcon("assets/library.png").getImage());
        setSize(700,500);
        setLayout(null);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(new Color(250,250,248));

        title = new JLabel("Library Management System");
        title.setFont(new Font("Segoe UI",Font.BOLD,26));
        title.setForeground(new Color(92,64,51));
        title.setBounds(150,20,400,35);
        add(title);

        subtitle = new JLabel("Return Book");
        subtitle.setFont(new Font("Segoe UI",Font.PLAIN,18));
        subtitle.setForeground(Color.GRAY);
        subtitle.setBounds(280,55,150,25);
        add(subtitle);

        issueIdLabel = createLabel("Issue ID",80,120);
        bookIdLabel = createLabel("Book ID",80,180);
        returnDateLabel = createLabel("Return Date",80,240);

        issueIdField = createField(220,120);
        bookIdField = createField(220,180);

        returnDateField = createField(220,240);
        returnDateField.setText(LocalDate.now().toString());

        returnButton = createButton("Return",70,350);
        clearButton = createButton("Clear",270,350);
        backButton = createButton("Back",470,350);

        issueIdField.requestFocus();

        setVisible(true);
    }

    private JLabel createLabel(String text,int x,int y){

        JLabel label = new JLabel(text);
        label.setBounds(x,y,120,30);
        label.setFont(new Font("Segoe UI",Font.BOLD,15));
        label.setForeground(new Color(92,64,51));
        add(label);

        return label;
    }

    private JTextField createField(int x,int y){

        JTextField field = new JTextField();
        field.setBounds(x,y,300,35);
        field.setFont(new Font("Segoe UI",Font.PLAIN,15));
        add(field);

        return field;
    }

    private JButton createButton(String text,int x,int y){

        JButton button = new JButton(text);
        button.setBounds(x,y,120,40);
        button.setFont(new Font("Segoe UI",Font.BOLD,15));
        button.setBackground(new Color(232,180,160));
        button.setForeground(new Color(92,64,51));
        button.setFocusPainted(false);

        button.addActionListener(this);

        add(button);

        return button;
    }

    private boolean emptyFields(){

        return issueIdField.getText().isEmpty()
            || bookIdField.getText().isEmpty()
            || returnDateField.getText().isEmpty();

    }


        public void actionPerformed(ActionEvent e) {

        if(e.getSource() == returnButton){

            if(emptyFields()){

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields");
                return;

            }

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Return this book?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION);

            if(choice != JOptionPane.YES_OPTION){

                return;

            }

            try{

                int issueId = Integer.parseInt(issueIdField.getText());
                int bookId = Integer.parseInt(bookIdField.getText());

                boolean returned = ReturnDatabase.returnBook(
                        issueId,
                        bookId,
                        returnDateField.getText());

                if(returned){

                    JOptionPane.showMessageDialog(
                            this,
                            "Book Returned Successfully!");

                    issueIdField.setText("");
                    bookIdField.setText("");
                    returnDateField.setText(LocalDate.now().toString());

                    issueIdField.requestFocus();

                }else{

                    JOptionPane.showMessageDialog(
                            this,
                            "Book Return Failed!");

                }

            }
            catch(NumberFormatException ex){

                JOptionPane.showMessageDialog(
                        this,
                        "Issue ID and Book ID must be numbers!");

            }

        }

        else if(e.getSource() == clearButton){

            issueIdField.setText("");
            bookIdField.setText("");
            returnDateField.setText(LocalDate.now().toString());

            issueIdField.requestFocus();

        }

        else if(e.getSource() == backButton){

            dispose();

        }

    }

}