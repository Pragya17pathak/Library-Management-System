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
import javax.swing.JPanel;
import javax.swing.JTextField;


public class StudentFrame extends JFrame implements ActionListener {

    JLabel title, subtitle, footer;
    JLabel nameLabel, courseLabel, contactLabel, searchLabel;

    JTextField nameField, courseField, contactField, searchField;

    JButton saveButton, searchButton, clearButton, backButton;

    JPanel panel;

    public StudentFrame() {

        setTitle("Library Management System");
        setIconImage(new ImageIcon("assets/library.png").getImage());
        setSize(760,600);
        setLayout(null);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(new Color(250,250,248));

        panel = new JPanel(null);
        panel.setBounds(40,30,660,500);
        panel.setBackground(new Color(255,248,240));
        panel.setBorder(BorderFactory.createLineBorder(new Color(216,195,165),2));
        add(panel);

        title = new JLabel("Student Management");
        title.setFont(new Font("Segoe UI",Font.BOLD,30));
        title.setForeground(new Color(92,64,51));
        title.setBounds(170,20,350,40);
        panel.add(title);

        subtitle = new JLabel("Add and Search Student Details");
        subtitle.setFont(new Font("Segoe UI",Font.PLAIN,15));
        subtitle.setForeground(Color.GRAY);
        subtitle.setBounds(190,60,280,20);
        panel.add(subtitle);

        nameLabel = createLabel("Student Name",80,100);
        courseLabel = createLabel("Course",80,175);
        contactLabel = createLabel("Contact Number",80,250);
        searchLabel = createLabel("Search (ID / Name)",80,325);

        nameField = createField(80,125);
        courseField = createField(80,200);
        contactField = createField(80,275);
        searchField = createField(80,350);

        saveButton = createButton("Save",60,420);
        searchButton = createButton("Search",205,420);
        clearButton = createButton("Clear",350,420);
        backButton = createButton("Back",495,420);

        footer = new JLabel("Library Management System | Developed by Pragya Pathak");
        footer.setBounds(150,475,360,20);
        footer.setFont(new Font("Segoe UI",Font.ITALIC,13));
        footer.setForeground(Color.GRAY);
        panel.add(footer);

        nameField.requestFocus();
        getRootPane().setDefaultButton(saveButton);

        setVisible(true);
    }

    private JLabel createLabel(String text,int x,int y){

        JLabel label = new JLabel(text);
        label.setBounds(x,y,180,25);
        label.setFont(new Font("Segoe UI",Font.BOLD,15));
        label.setForeground(new Color(92,64,51));
        panel.add(label);

        return label;
    }

    private JTextField createField(int x,int y){

        JTextField field = new JTextField();
        field.setBounds(x,y,500,38);
        field.setFont(new Font("Segoe UI",Font.PLAIN,15));
        field.setBorder(BorderFactory.createLineBorder(new Color(216,195,165)));
        panel.add(field);

        return field;
    }

    private JButton createButton(String text,int x,int y){

        JButton button = new JButton(text);
        button.setBounds(x,y,120,45);
        button.setBackground(new Color(232,180,160));
        button.setForeground(new Color(92,64,51));
        button.setFont(new Font("Segoe UI",Font.BOLD,15));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(216,195,165)));
        button.addActionListener(this);
        panel.add(button);

        return button;
    }

    private boolean emptyFields(){

        return nameField.getText().isEmpty()
            || courseField.getText().isEmpty()
            || contactField.getText().isEmpty();

    }

        public void actionPerformed(ActionEvent e) {

        if(e.getSource() == saveButton){

            if(emptyFields()){

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields");
                return;
            }

            boolean saved = StudentDatabase.addStudent(
                    nameField.getText(),
                    courseField.getText(),
                    contactField.getText());

            if(saved){

                JOptionPane.showMessageDialog(
                        this,
                        "Student Added Successfully!");

                nameField.setText("");
                courseField.setText("");
                contactField.setText("");

                nameField.requestFocus();

            }else{

                JOptionPane.showMessageDialog(
                        this,
                        "Student Not Added!");

            }

        }

        else if(e.getSource() == searchButton){

            if(searchField.getText().isEmpty()){

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter Student ID or Name");
                return;

            }

            try{

                ResultSet rs = StudentDatabase.searchStudent(
                        searchField.getText());

                if(rs.next()){

                    String details =
                            "Student ID : " + rs.getInt("student_id") +
                            "\n\nStudent Name : " + rs.getString("name") +
                            "\nCourse : " + rs.getString("course") +
                            "\nContact : " + rs.getString("contact");

                    JOptionPane.showMessageDialog(
                            this,
                            details,
                            "Student Details",
                            JOptionPane.INFORMATION_MESSAGE);

                }else{

                    JOptionPane.showMessageDialog(
                            this,
                            "Student Not Found!");

                }

            }catch(Exception ex){

                JOptionPane.showMessageDialog(
                        this,
                        "Error while searching student!");

            }

        }

        else if(e.getSource() == clearButton){

            nameField.setText("");
            courseField.setText("");
            contactField.setText("");
            searchField.setText("");

            nameField.requestFocus();

        }

        else if(e.getSource() == backButton){

            dispose();

        }

    }

}