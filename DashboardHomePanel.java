import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class DashboardHomePanel extends JPanel {

    public DashboardHomePanel() {

        setLayout(new BorderLayout());
        setBackground(new Color(250,250,248));
        setBorder(new EmptyBorder(25,25,25,25));

        JLabel heading = new JLabel("Library Dashboard");
        heading.setFont(new Font("Segoe UI",Font.BOLD,28));
        heading.setForeground(new Color(92,64,51));

        JLabel subHeading = new JLabel("Welcome Administrator");
        subHeading.setFont(new Font("Segoe UI",Font.PLAIN,16));
        subHeading.setForeground(Color.GRAY);

        JPanel top = new JPanel(new GridLayout(2,1));
        top.setBackground(new Color(250,250,248));

        top.add(heading);
        top.add(subHeading);

        add(top,BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(2,2,20,20));
        cards.setBackground(new Color(250,250,248));

        cards.add(createCard("Total Books",
                String.valueOf(DashboardDatabase.getTotalBooks())));

        cards.add(createCard("Students",
                String.valueOf(DashboardDatabase.getTotalStudents())));

        cards.add(createCard("Issued Books",
                String.valueOf(DashboardDatabase.getIssuedBooks())));

        cards.add(createCard("Available Books",
                String.valueOf(DashboardDatabase.getAvailableBooks())));

        add(cards,BorderLayout.CENTER);

    }

    private JPanel createCard(String title,String value){

        JPanel panel=new JPanel();

        panel.setLayout(new BorderLayout());

        panel.setBackground(Color.WHITE);

        panel.setBorder(BorderFactory.createCompoundBorder(

                BorderFactory.createLineBorder(new Color(220,220,220),1),

                new EmptyBorder(20,20,20,20)

        ));

        JLabel t=new JLabel(title);

        t.setFont(new Font("Segoe UI",Font.BOLD,18));

        t.setForeground(new Color(92,64,51));

        JLabel v=new JLabel(value);

        v.setFont(new Font("Segoe UI",Font.BOLD,34));

        v.setHorizontalAlignment(SwingConstants.CENTER);

        v.setForeground(new Color(232,180,160));

        panel.add(t,BorderLayout.NORTH);

        panel.add(v,BorderLayout.CENTER);

        return panel;

    }

}