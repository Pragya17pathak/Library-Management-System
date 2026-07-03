import java.awt.CardLayout;

import javax.swing.JPanel;

public class MainPanel extends JPanel {

    CardLayout cardLayout;

    public MainPanel() {
        cardLayout = new CardLayout();
        setLayout(cardLayout);
    }

    public void addPanel(String name, JPanel panel) {
        add(panel, name);
    }

    public void showPanel(String name) {
        cardLayout.show(this, name);
    }
}