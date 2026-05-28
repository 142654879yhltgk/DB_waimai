import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class canteen {
    private JButton Button2;
    private JButton Button3;
    private JButton Button4;
    private JButton Button1;
    private JPanel panel;
    public  JPanel getMainPanel() {
        return panel;
    }

    public canteen(){



        Button4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel.setVisible(false);
                seller.frame.setVisible(false);
            }
        });
    }
}
