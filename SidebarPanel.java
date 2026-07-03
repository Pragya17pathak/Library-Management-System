import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JPanel;

public class SidebarPanel extends JPanel {

    public SidebarPanel(ActionListener listener) {

        setLayout(new GridLayout(7,1,10,10));

        setBackground(new Color(245,245,245));

        add(createButton("Dashboard",listener));

        add(createButton("Add Book",listener));

        add(createButton("Search Book",listener));

        add(createButton("Students",listener));

        add(createButton("Issue Book",listener));

        add(createButton("Return Book",listener));

        add(createButton("Logout",listener));

    }

    private JButton createButton(String text,ActionListener listener){

        JButton button=new JButton(text);

        button.setFont(new Font("Segoe UI",Font.BOLD,15));

        button.setFocusPainted(false);

        button.addActionListener(listener);

        return button;

    }

}