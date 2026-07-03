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
import javax.swing.JTextField;

public class AddBookFrame extends JFrame implements ActionListener {

    JLabel title, subtitle;
    JLabel bookNameLabel, authorLabel, categoryLabel, quantityLabel;

    JTextField bookNameField, authorField, categoryField, quantityField;

    JButton saveButton, clearButton, backButton;

    public AddBookFrame() {

        setTitle("Library Management System");
        setIconImage(new ImageIcon("assets/library.png").getImage());
        setSize(700,520);
        setLayout(null);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(new Color(250,250,248));

        title = new JLabel("Library Management System");
        title.setFont(new Font("Segoe UI",Font.BOLD,26));
        title.setForeground(new Color(92,64,51));
        title.setBounds(170,20,350,35);
        add(title);

        subtitle = new JLabel("Add New Book");
        subtitle.setFont(new Font("Segoe UI",Font.PLAIN,18));
        subtitle.setForeground(Color.GRAY);
        subtitle.setBounds(270,55,150,25);
        add(subtitle);

        bookNameLabel = createLabel("Book Name",70,120);
        authorLabel = createLabel("Author",70,170);
        categoryLabel = createLabel("Category",70,220);
        quantityLabel = createLabel("Quantity",70,270);

        bookNameField = createField(220,120);
        authorField = createField(220,170);
        categoryField = createField(220,220);
        quantityField = createField(220,270);

        saveButton = createButton("Save",70,370);
        clearButton = createButton("Clear",270,370);
        backButton = createButton("Back",470,370);

        setVisible(true);
    }

    private JLabel createLabel(String text,int x,int y){

        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI",Font.BOLD,15));
        label.setForeground(new Color(92,64,51));
        label.setBounds(x,y,120,30);
        add(label);

        return label;
    }

    private JTextField createField(int x,int y){

        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI",Font.PLAIN,15));
        field.setBounds(x,y,320,35);
        add(field);

        return field;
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

    public void actionPerformed(ActionEvent e){

        if(e.getSource()==saveButton){

            if(bookNameField.getText().isEmpty() ||
               authorField.getText().isEmpty() ||
               categoryField.getText().isEmpty() ||
               quantityField.getText().isEmpty()){

                JOptionPane.showMessageDialog(this,"Please fill all fields");
                return;
            }

            boolean saved = BookDatabase.addBook(
                    bookNameField.getText(),
                    authorField.getText(),
                    categoryField.getText(),
                    Integer.parseInt(quantityField.getText())
            );

            if(saved){

                JOptionPane.showMessageDialog(this,"Book Added Successfully!");

                bookNameField.setText("");
                authorField.setText("");
                categoryField.setText("");
                quantityField.setText("");

            }else{

                JOptionPane.showMessageDialog(this,"Book Not Added!");

            }

        }

        else if(e.getSource()==clearButton){

            bookNameField.setText("");
            authorField.setText("");
            categoryField.setText("");
            quantityField.setText("");

        }

        else if(e.getSource()==backButton){

            dispose();

        }

    }

}