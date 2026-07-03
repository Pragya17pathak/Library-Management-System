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

public class IssueBookFrame extends JFrame implements ActionListener {

    JLabel title, subtitle;
    JLabel bookIdLabel, studentIdLabel, issueDateLabel;

    JTextField bookIdField, studentIdField, issueDateField;

    JButton issueButton, clearButton, backButton;

    public IssueBookFrame() {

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

        subtitle = new JLabel("Issue Book");
        subtitle.setFont(new Font("Segoe UI",Font.PLAIN,18));
        subtitle.setForeground(Color.GRAY);
        subtitle.setBounds(285,55,150,25);
        add(subtitle);

        bookIdLabel = createLabel("Book ID",80,120);
        studentIdLabel = createLabel("Student ID",80,180);
        issueDateLabel = createLabel("Issue Date",80,240);

        bookIdField = createField(220,120);
        studentIdField = createField(220,180);

        issueDateField = createField(220,240);
        issueDateField.setText(LocalDate.now().toString());

        issueButton = createButton("Issue",70,350);
        clearButton = createButton("Clear",270,350);
        backButton = createButton("Back",470,350);

        bookIdField.requestFocus();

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

        return bookIdField.getText().isEmpty()
            || studentIdField.getText().isEmpty()
            || issueDateField.getText().isEmpty();

    }

        public void actionPerformed(ActionEvent e) {

        if(e.getSource() == issueButton){

            if(emptyFields()){

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields");
                return;

            }

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Issue this book?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION);

            if(choice != JOptionPane.YES_OPTION){

                return;

            }

            try{

                int bookId = Integer.parseInt(bookIdField.getText());
                int studentId = Integer.parseInt(studentIdField.getText());

                boolean issued = IssueDatabase.issueBook(
                        bookId,
                        studentId,
                        issueDateField.getText());

                if(issued){

                    JOptionPane.showMessageDialog(
                            this,
                            "Book Issued Successfully!");

                    bookIdField.setText("");
                    studentIdField.setText("");
                    issueDateField.setText(LocalDate.now().toString());

                    bookIdField.requestFocus();

                }else{

                    JOptionPane.showMessageDialog(
                            this,
                            "Book Issue Failed!");

                }

            }
            catch(NumberFormatException ex){

                JOptionPane.showMessageDialog(
                        this,
                        "Book ID and Student ID must be numbers!");

            }

        }

        else if(e.getSource() == clearButton){

            bookIdField.setText("");
            studentIdField.setText("");
            issueDateField.setText(LocalDate.now().toString());

            bookIdField.requestFocus();

        }

        else if(e.getSource() == backButton){

            dispose();

        }

    }

}